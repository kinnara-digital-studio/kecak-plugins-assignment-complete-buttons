package com.kinnara.kecakplugins.buttons;

import java.util.Map;

import org.joget.apps.app.service.AppUtil;
import org.joget.apps.form.model.Form;
import org.joget.apps.form.model.FormBuilderPaletteElement;
import org.joget.apps.form.model.FormData;
import org.joget.apps.form.model.FormRow;
import org.joget.apps.form.model.FormRowSet;
import org.joget.apps.form.service.FormUtil;
import org.joget.apps.workflow.lib.AssignmentCompleteButton;

public class SubmitButtons extends AssignmentCompleteButton implements FormBuilderPaletteElement{
	public FormData actionPerformed(Form form, FormData formData) {
		formData = super.actionPerformed(form, formData);
		
//		AppService appService = (AppService) FormUtil.getApplicationContext().getBean("appService");
//        formData = appService.submitForm(form, formData, false);
		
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
		return AppUtil.readPluginResource(getClassName(), "properties/SubmitButtons.json", null, true, "messages/SubmitButtons");
	}

	@Override
	public String getDescription() {
		return "Kecak Custom Submit Buttons. Artifact ID : " + getClass().getPackage().getImplementationTitle();
	}

	@Override
	public String getName() {
		return "Submit Buttons";
	}

	@Override
	public String getVersion() {
		return getClass().getPackage().getImplementationVersion();
	}
	
	@Override
	public String renderTemplate(FormData arg0, Map arg1) {
		arg1.put("value", FormUtil.getElementPropertyValue(this, arg0));
		return FormUtil.generateElementHtml(this, arg0, "SubmitButtons.ftl", arg1);
	}
	
	public int getFormBuilderPosition() {
	    return 100;
	}
	
	
	public String getFormBuilderCategory() {
		return "Kecak";
	}
	
	public String getFormBuilderTemplate() {
		return "<label><button type='submit' value='Submit' >Approve</button> </label> "
				+ "<label><button type='submit' value='Reject'>Reject</button> </label>";
    }

	public String getFormBuilderIcon() {
		return null;
	}

}
