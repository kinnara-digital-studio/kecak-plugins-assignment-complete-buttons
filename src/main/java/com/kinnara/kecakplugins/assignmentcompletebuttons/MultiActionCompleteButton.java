package com.kinnara.kecakplugins.assignmentcompletebuttons;

import org.joget.apps.app.dao.MessageDao;
import org.joget.apps.app.model.AppDefinition;
import org.joget.apps.app.model.Message;
import org.joget.apps.app.service.AppUtil;
import org.joget.apps.form.model.Form;
import org.joget.apps.form.model.FormData;
import org.joget.apps.form.model.FormPermission;
import org.joget.apps.form.service.FormUtil;
import org.joget.apps.userview.model.UserviewPermission;
import org.joget.apps.workflow.lib.AssignmentCompleteButton;
import org.joget.directory.model.service.DirectoryManager;
import org.joget.plugin.base.PluginManager;
import org.joget.workflow.model.service.WorkflowManager;
import org.joget.workflow.util.WorkflowUtil;
import org.springframework.context.ApplicationContext;

import java.util.*;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class MultiActionCompleteButton extends AssignmentCompleteButton {
    @Override
    public FormData actionPerformed(Form form, final FormData formData) {
        WorkflowManager workflowManager = (WorkflowManager) AppUtil.getApplicationContext().getBean("workflowManager");
        // get value
        String id = getPropertyString(FormUtil.PROPERTY_ID);
        if (id != null) {
            String value = FormUtil.getElementPropertyValue(this, formData);
            if (value != null) {
                final boolean isDoValidation = Stream.of(getProperty("options"))
                        .filter(Objects::nonNull)
                        .flatMap(o -> Arrays.stream((Object[]) o))
                        .map(o -> (Map<String, String>) o)
                        .noneMatch(m -> value.equalsIgnoreCase(m.get("value")) && "true".equalsIgnoreCase(m.get("ignoreValidation")));
                formData.setDoValidation(isDoValidation);

                workflowManager.activityVariable(formData.getActivityId(), getPropertyString("workflowVariable"), value);
            }
        }
        return super.actionPerformed(form, formData);
    }

    @Override
    public String getClassName() {
        return this.getClass().getName();
    }

    @Override
    public String getLabel() {
        return this.getName();
    }

    public String getPropertyOptions() {
        return AppUtil.readPluginResource(getClassName(), "properties/MultiActionCompleteButton.json", null, true, "messages/MultiActionCompleteButton");
    }

    @Override
    public String getDescription() {
        return getClass().getPackage().getImplementationTitle();
    }

    @Override
    public String getName() {
        return "Multi Action Complete Button";
    }

    @Override
    public String getVersion() {
        return getClass().getPackage().getImplementationVersion();
    }

    private UserviewPermission getPermissionObject(String permissionPropertyName, FormData formData) {
        DirectoryManager directoryManager = (DirectoryManager) AppUtil.getApplicationContext().getBean("directoryManager");
        PluginManager pluginManager = (PluginManager) AppUtil.getApplicationContext().getBean("pluginManager");

        if (permissionPropertyName == null || permissionPropertyName.isEmpty())
            return null;

        Map<String, Object> propertyPermission = (Map<String, Object>) getProperty(permissionPropertyName);
        String className = (String) propertyPermission.get("className");
        Map<String, Object> properties = (Map<String, Object>) propertyPermission.get("properties");

        UserviewPermission permission = (UserviewPermission) pluginManager.getPlugin(className);
        if (permission != null) {
            if (properties != null)
                permission.setProperties(properties);

            if (permission instanceof FormPermission) {
                ((FormPermission) permission).setFormData(formData);
            }

            permission.setCurrentUser(directoryManager.getUserByUsername(WorkflowUtil.getCurrentUsername()));
        }

        return permission;
    }

    protected String renderTemplate(String template, FormData formData, Map properties) {
        AppDefinition appDef = (AppDefinition) getProperty("appDefinition");
        ApplicationContext appContext = AppUtil.getApplicationContext();
        MessageDao messageDao = (MessageDao) appContext.getBean("messageDao");

        List<Map<String, String>> options = Stream.of(getProperty("options"))
                .filter(Objects::nonNull)
                .flatMap(o -> Arrays.stream((Object[]) o))
                .map(o -> (Map<String, String>) o)

                // filter by permission
                .filter(m -> Optional.ofNullable(m.get("permissionGroup"))
                        .map(s -> getPermissionObject(s, formData))
                        .map(UserviewPermission::isAuthorize)
                        .orElse(true))

                .map(m -> {
                    final String style = m.get("actionType");

                    final String classStyle;
                    if (style.equalsIgnoreCase("complete")) {
                        classStyle = "btn btn-small btn-success";
                    } else if (style.equals("revise")) {
                        classStyle = "btn btn-info btn-small";
                    } else if (style.equals("reject")) {
                        classStyle = "btn btn-small btn-danger";
                    } else {
                        classStyle = "btn btn-primary form-button";
                    }

                    m.put("classStyle", classStyle);
                    if (appDef != null) {
                        Message message = messageDao.loadByMessageKey(m.get("confirmationMessage"), AppUtil.getAppLocale(), appDef);
                        if (message != null) {
                            m.put("confirmationMessage", message.getMessage());
                        }
                    }

                    return m;
                })
                .collect(Collectors.toList());

        properties.put("options", options);

        return FormUtil.generateElementHtml(this, formData, template, properties);
    }

    @Override
    public String renderTemplate(FormData formData, Map properties) {
        return this.renderTemplate("MultiActionCompleteButton.ftl", formData, properties);
    }

    @Override
    public String renderAceTemplate(FormData formData, @SuppressWarnings("rawtypes") Map dataModel) {
        return this.renderTemplate("MultiActionCompleteButtonACE.ftl", formData, dataModel);
    }
}
