package com.kinnara.kecakplugins.buttons;

import org.joget.apps.app.service.AppUtil;
import org.joget.apps.form.model.Form;
import org.joget.apps.form.model.FormData;
import org.joget.apps.form.service.FormUtil;
import org.joget.apps.workflow.lib.AssignmentCompleteButton;
import org.joget.workflow.model.service.WorkflowManager;

import java.util.Map;

public class ActionCompleteButton extends AssignmentCompleteButton {
    @Override
    public FormData actionPerformed(Form form, FormData formData) {
        WorkflowManager workflowManager = (WorkflowManager) AppUtil.getApplicationContext().getBean("workflowManager");
        // get value
        String id = getPropertyString(FormUtil.PROPERTY_ID);
        if (id != null) {
            String value = FormUtil.getElementPropertyValue(this, formData);
            if (value != null) {
                workflowManager.activityVariable(formData.getActivityId(), getPropertyString("workflowVariable"),value);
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
        return AppUtil.readPluginResource(getClassName(), "properties/ActionCompleteButton.json", null, true, "messages/SubmitButtons");
    }

    @Override
    public String getDescription() {
        return getClass().getPackage().getImplementationTitle();
    }

    @Override
    public String getName() {
        return "Action Complete Button";
    }

    @Override
    public String getVersion() {
        return getClass().getPackage().getImplementationVersion();
    }

    @Override
    public String renderTemplate(FormData formData, Map properties) {
        return FormUtil.generateElementHtml(this, formData, "ActionCompleteButton.ftl", properties);
    }
}
