package com.kinnarastudio.kecakplugins.assignmentcompletebuttons.datalist.action;

import org.joget.apps.app.service.AppUtil;
import org.joget.apps.datalist.model.DataList;
import org.joget.apps.datalist.model.DataListActionDefault;
import org.joget.apps.datalist.model.DataListActionResult;
import org.joget.plugin.base.PluginManager;
import org.joget.workflow.model.WorkflowAssignment;
import org.joget.workflow.model.service.WorkflowManager;
import org.joget.workflow.util.WorkflowUtil;
import org.springframework.context.ApplicationContext;

import javax.servlet.http.HttpServletRequest;
import java.util.*;
import java.util.stream.Collectors;

/**
 * Complete Assignment DataList Action
 */
public class CompleteAssignmentDataListAction extends DataListActionDefault {
    public final static String LABEL = "Complete Assignment";

    @Override
    public String getLinkLabel() {
        String label = getPropertyString("label");
        if (label == null || label.isEmpty()) {
            label = getLabel();
        }
        return label;
    }

    @Override
    public String getHref() {
        return getPropertyString("href");
    }

    @Override
    public String getTarget() {
        return "post";
    }

    @Override
    public String getHrefParam() {
        return getPropertyString("hrefParam");
    }

    @Override
    public String getHrefColumn() {
        return getPropertyString("hrefColumn");
    }

    @Override
    public String getConfirmation() {
        String confirm = getPropertyString("confirmation");
        if (confirm == null || confirm.isEmpty()) {
            confirm = "Please Confirm";
        }
        return confirm;
    }

    @Override
    public DataListActionResult executeAction(DataList dataList, String[] rowKeys) {
        // only allow POST
        if (!isPostMethod()) {
            return null;
        }

        final ApplicationContext appContext = AppUtil.getApplicationContext();
        final WorkflowManager workflowManager = (WorkflowManager) appContext.getBean("workflowManager");
        final String username = WorkflowUtil.getCurrentUsername();

        final Map<String, String> worklfowVariables = getWorkflowVariables();

        getOpenActivities(rowKeys)
                .forEach(a -> {
                    final String activityId = a.getActivityId();
                    final String processId = a.getProcessId();
                    final String processDefId = a.getProcessDefId();

                    // set workflow variables
                    workflowManager.activityVariables(activityId, worklfowVariables);

                    // complete assignment
                    workflowManager.assignmentForceComplete(processDefId, processId, activityId, username);
                });

        return new DataListActionResult() {{
            setType(DataListActionResult.TYPE_REDIRECT);
            setUrl(getRedirectUrl());
        }};

    }

    @Override
    public String getName() {
        return LABEL;
    }

    @Override
    public String getVersion() {
        PluginManager pluginManager = (PluginManager) AppUtil.getApplicationContext().getBean("pluginManager");
        ResourceBundle resourceBundle = pluginManager.getPluginMessageBundle(getClassName(), "/messages/BuildNumber");
        String buildNumber = resourceBundle.getString("buildNumber");
        return buildNumber;
    }

    @Override
    public String getDescription() {
        return getClass().getPackage().getImplementationTitle();
    }

    @Override
    public String getLabel() {
        return LABEL;
    }

    @Override
    public String getClassName() {
        return getClass().getName();
    }

    @Override
    public String getPropertyOptions() {
        return AppUtil.readPluginResource(getClassName(), "/properties/datalist/action/CompleteAssignmentDataListAction.json");
    }

    protected boolean isPostMethod() {
        HttpServletRequest request = WorkflowUtil.getHttpServletRequest();

        return Optional.ofNullable(request)
                .map(HttpServletRequest::getMethod)
                .map("POST"::equalsIgnoreCase)
                .orElse(false);
    }

    protected Collection<WorkflowAssignment> getOpenActivities(String[] rowKeys) {
        final ApplicationContext appContext = AppUtil.getApplicationContext();
        final WorkflowManager workflowManager = (WorkflowManager) appContext.getBean("workflowManager");

        return Arrays.stream(rowKeys)
                .map(s -> workflowManager.getAssignmentByRecordId(s, null, null, null))
                .collect(Collectors.toSet());
    }

    protected Map<String, String> getWorkflowVariables() {
        return Optional.ofNullable((Object[]) getProperty("workflowVariables"))
                .stream()
                .flatMap(Arrays::stream)
                .map(o -> (Map<String, String>) o)
                .collect(Collectors.toMap(m -> m.get("variable"), m -> AppUtil.processHashVariable(m.get("value"), null, null, null)));
    }

    protected String getRedirectUrl() {
        final HttpServletRequest request = WorkflowUtil.getHttpServletRequest();
        return Optional.ofNullable(request)
                .map(r -> r.getHeader("Referer"))
                .map(s -> s.replaceAll("d-[0-9]+-ac=rowAction_[0-9]+(?=&)", ""))
                .orElse("REFERER");
    }

    @Override
    public boolean isPermitted() {
        return super.isPermitted();
    }
}
