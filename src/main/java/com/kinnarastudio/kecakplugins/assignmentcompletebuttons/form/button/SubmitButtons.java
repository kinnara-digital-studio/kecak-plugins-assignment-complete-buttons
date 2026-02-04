package com.kinnarastudio.kecakplugins.assignmentcompletebuttons.form.button;

import org.joget.apps.app.service.AppUtil;
import org.joget.apps.form.model.*;
import org.joget.apps.form.service.FormUtil;
import org.joget.apps.workflow.lib.AssignmentCompleteButton;
import org.joget.plugin.base.PluginManager;

import java.util.Map;
import java.util.ResourceBundle;

@Deprecated
public class SubmitButtons extends AssignmentCompleteButton implements FormBuilderPaletteElement {

    public FormData actionPerformed(Form form, FormData formData) {
        formData = super.actionPerformed(form, formData);
        formData.addFormResult("assignmentComplete", "true");

        return formData;
    }

    @Override
    public FormRowSet formatData(FormData formData) {
        FormRowSet rowSet = null;

        // get value
        String id = getPropertyString(FormUtil.PROPERTY_ID);
        if (id != null) {
            String value = FormUtil.getElementPropertyValue(this, formData);
            if (value != null) {
                // set value into Properties and FormRowSet object
                FormRow result = new FormRow();
                result.setProperty(id, value);
                rowSet = new FormRowSet();
                rowSet.add(result);
            }
        }

        return rowSet;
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
		return AppUtil.readPluginResource(getClassName(), "properties/form/button/SubmitButtons.json", null, true, "messages/SubmitButtons");
	}

	@Override
	public String getDescription() {
		return "DEPRECATED; " + getClass().getPackage().getImplementationTitle();
	}

	@Override
	public String getName() {
		return "Submit Buttons (DEPRECATED)";
	}

	@Override
	public String getVersion() {
		PluginManager pluginManager = (PluginManager) AppUtil.getApplicationContext().getBean("pluginManager");
		ResourceBundle resourceBundle = pluginManager.getPluginMessageBundle(getClassName(), "/messages/BuildNumber");
		String buildNumber = resourceBundle.getString("buildNumber");
		return buildNumber;
	}
	
	@Override
	public String renderTemplate(FormData arg0, Map arg1) {
		arg1.put("value", FormUtil.getElementPropertyValue(this, arg0));
		return FormUtil.generateElementHtml(this, arg0, "SubmitButtons.ftl", arg1);
	}

	public int getFormBuilderPosition() {
	    return 100;
	}

    @Override
    public String getFormBuilderIcon() {
        return null;
    }


    public String getFormBuilderCategory() {
		return "Kecak";
	}

	public String getFormBuilderTemplate() {
        return "<label><button type='submit' value='Submit' >Approve</button> </label> "
                + "<label><button type='submit' value='Reject'>Reject</button> </label>";
    }
}
