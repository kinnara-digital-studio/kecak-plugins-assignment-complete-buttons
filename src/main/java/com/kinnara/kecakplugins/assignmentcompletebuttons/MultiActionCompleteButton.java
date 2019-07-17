package com.kinnara.kecakplugins.assignmentcompletebuttons;

import org.joget.apps.app.service.AppUtil;
import org.joget.apps.form.model.Form;
import org.joget.apps.form.model.FormData;
import org.joget.apps.form.service.FormUtil;
import org.joget.apps.userview.model.UserviewPermission;
import org.joget.apps.workflow.lib.AssignmentCompleteButton;
import org.joget.commons.util.LogUtil;
import org.joget.directory.model.service.DirectoryManager;
import org.joget.plugin.base.PluginManager;
import org.joget.workflow.model.service.WorkflowManager;
import org.joget.workflow.util.WorkflowUtil;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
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
                formData.setDoValidation(Stream.of(getProperty("options"))
                        .filter(Objects::nonNull)
                        .flatMap(o -> Arrays.stream((Object[])o))
                        .map(o -> (Map<String, String>)o)
                        .noneMatch(m -> value.equalsIgnoreCase(m.get("value")) && "true".equalsIgnoreCase(m.get("ignoreValidation"))));

//                Stream.of(getProperty("options"))
//                        .filter(Objects::nonNull)
//                        .flatMap(o -> Arrays.stream((Object[])o))
//                        .map(o -> (Map<String, String>)o)
//                        .filter(m -> value.equalsIgnoreCase(m.get("value")) && "true".equalsIgnoreCase(m.get("ignoreValidation")))
//                        .forEach(v -> formData.setDoValidation(false));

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

    @Override
    public String renderTemplate(FormData formData, Map properties) {
        Stream.of(getProperty("options"))
                .filter(Objects::nonNull)
                .flatMap(o -> Arrays.stream((Object[])o))
                .map(o -> (Map<String, String>)o)
                .forEach(m -> {
                    UserviewPermission permission = getPermissionObject(m.get("permissionGroup"), formData);
                    if(permission != null) {
                        m.put("hasPermission", String.valueOf(permission.isAuthorize()));
                    } else {
                        LogUtil.warn(getClassName(), "Error generating permission [" + m.get("permissionGroup") + "]");
                        m.put("hasPermission", String.valueOf(true));
                    }
                    
                    String classStyle = "";
                    String style = m.get("actionType");
                    if(style.equalsIgnoreCase("complete")) {
                    	classStyle = "btn btn-small btn-success";
                    }else if(style.equals("revise")) {
                    	classStyle = "btn btn-info btn-small";
                    }else if(style.equals("reject")) {
                    	classStyle = "btn btn-small btn-danger";
                    }
                    m.put("classStyle", classStyle);
                });
        
        
        return FormUtil.generateElementHtml(this, formData, "MultiActionCompleteButton.ftl", properties);
    }

    private UserviewPermission getPermissionObject(String permissionPropertyName, FormData formData) {
        DirectoryManager directoryManager = (DirectoryManager) AppUtil.getApplicationContext().getBean("directoryManager");
        PluginManager pluginManager = (PluginManager)AppUtil.getApplicationContext().getBean("pluginManager");

        if(permissionPropertyName == null || permissionPropertyName.isEmpty())
            return null;

        Map<String, Object> propertyPermission = (Map<String, Object>)getProperty(permissionPropertyName);
        String className = (String)propertyPermission.get("className");
        Map<String, Object> properties = (Map<String, Object>)propertyPermission.get("properties");

        UserviewPermission permission = (UserviewPermission) pluginManager.getPlugin(className);
        if(permission != null) {
            if(properties != null)
                permission.setProperties(properties);

            permission.setFormData(formData);
            permission.setCurrentUser(directoryManager.getUserByUsername(WorkflowUtil.getCurrentUsername()));
        }

        return permission;
    }
}
