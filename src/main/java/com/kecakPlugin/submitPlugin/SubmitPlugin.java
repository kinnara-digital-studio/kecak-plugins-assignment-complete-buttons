package com.kecakPlugin.submitPlugin;

import java.util.Map;

import org.joget.apps.app.service.AppService;
import org.joget.apps.app.service.AppUtil;
import org.joget.apps.form.model.Form;
import org.joget.apps.form.model.FormBuilderPaletteElement;
import org.joget.apps.form.model.FormButton;
import org.joget.apps.form.model.FormData;
import org.joget.apps.form.service.FormUtil;
import org.joget.workflow.model.WorkflowAssignment;
import org.joget.workflow.model.service.WorkflowManager;

public class SubmitPlugin extends FormButton implements FormBuilderPaletteElement{
	
	
	public FormData actionPerformed(Form form, FormData formData) {
		// TODO Auto-generated method stub
		AppService appService = (AppService) FormUtil.getApplicationContext().getBean("appService");
        FormData updatedFormData = appService.submitForm(form, formData, false);
        
		return updatedFormData;
	}

	
	public String getClassName() {
		// TODO Auto-generated method stub
		return this.getClass().getName();
	}

	public String getLabel() {
		// TODO Auto-generated method stub
		return this.getName();
	}

	public String getPropertyOptions() {
		// TODO Auto-generated method stub
		return AppUtil.readPluginResource(getClassName(), "properties/SubmitPlugin.json", null, true, "messages/SubmitPlugin");
	}

	public String getDescription() {
		// TODO Auto-generated method stub
		return "Submit Options Plugins";
	}

	public String getName() {
		// TODO Auto-generated method stub
		return "Submit Options Plugins";
	}

	public String getVersion() {
		// TODO Auto-generated method stub
		return "1.00";
	}
	
	@Override
	public String renderTemplate(FormData arg0, Map arg1) {
		// TODO Auto-generated method stub
		return FormUtil.generateElementHtml(this, arg0, "SubmitPlugin.ftl", arg1);
	}
	
	public int getFormBuilderPosition() {
	    return 1;
	}
	
	
	public String getFormBuilderCategory() {
		// TODO Auto-generated method stub
		return "Training";
	}
	
	public String getFormBuilderTemplate() {
		return "<label><button type='submit' value='Submit' >Approve</button> </label> "
				+ "<label><button type='submit' value='Reject'>Reject</button> </label>";
    }

	public String getFormBuilderIcon() {
		// TODO Auto-generated method stub
		return null;
	}

}
