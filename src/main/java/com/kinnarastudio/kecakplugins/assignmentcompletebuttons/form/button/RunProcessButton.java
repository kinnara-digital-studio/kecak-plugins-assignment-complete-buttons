package com.kinnarastudio.kecakplugins.assignmentcompletebuttons.form.button;

import java.util.HashMap;
import java.util.Map;
import java.util.ResourceBundle;

import org.joget.apps.app.service.AppUtil;
import org.joget.apps.form.model.Form;
import org.joget.apps.form.model.FormBuilderPaletteElement;
import org.joget.apps.form.model.FormData;
import org.joget.apps.form.service.FormUtil;
import org.joget.apps.workflow.lib.AssignmentWithdrawButton;
import org.joget.commons.util.LogUtil;
import org.joget.plugin.base.PluginManager;
import org.joget.workflow.model.WorkflowAssignment;
import org.joget.workflow.model.WorkflowProcessResult;
import org.joget.workflow.model.service.WorkflowManager;
import org.springframework.context.ApplicationContext;

/**
 * Consider creating its own project
 */
@Deprecated
public class RunProcessButton extends AssignmentWithdrawButton implements FormBuilderPaletteElement{
	@Override
	public FormData actionPerformed(Form form, FormData formData) {
		System.out.println("RunProcessButton actionPerformed");
		ApplicationContext appContext = AppUtil.getApplicationContext();
		String appId = AppUtil.getCurrentAppDefinition().getAppId();
		WorkflowManager workflowManager = (WorkflowManager)appContext.getBean("workflowManager");
		WorkflowAssignment wfAssignment = workflowManager.getAssignment(formData.getActivityId());
		String processId = getPropertyString("processDefId");
		String currentUser = workflowManager.getWorkflowUserManager().getCurrentUsername();
		
		// get workflow variable list
		Map<String, String> variables = new HashMap<String, String>();
		Object[] workflowVariableRowSet = (Object[])getProperty("workflowVariables");
		for(Object o : workflowVariableRowSet) {
			Map<String, String> workflowVariableRow = (Map<String, String>)o;
			String variable = workflowVariableRow.get("variableName");
			String value = AppUtil.processHashVariable(workflowVariableRow.get("value"), wfAssignment, null, null);
			variables.put(variable, value.replaceAll("#[a-z,A-Z,_]+[a-z,A-Z,_,0-9]*\\.[^#]+#", ""));
		}
		
		WorkflowProcessResult processResult = workflowManager.processStart(appId + "#latest#" + processId, variables, currentUser);
		if(processResult != null)
			LogUtil.info(getClassName(), "Starting process [" + processResult.getProcess().getId() + "]");
		else
			LogUtil.warn(getClassName(), "Error starting process [" + processId + "]");
		
		return super.actionPerformed(form, formData);
	}
	
	public String getFormBuilderTemplate() {
		return "<label><button type='Submit' value='run' >Run Process</button> </label>";
    }
	
	@Override
	public String renderTemplate(FormData arg0, Map arg1) {
		arg1.put("value", FormUtil.getElementPropertyValue(this, arg0));
		return FormUtil.generateElementHtml(this, arg0, "RunProcessButton.ftl", arg1);
	}
	
	public String getPropertyOptions() {
		return AppUtil.readPluginResource(getClassName(), "properties/form/button/RunProcessButton.json", null, true, "messages/RunProcessButton");
	}
	
	@Override
	public String getLabel() {
		return getName();
	}
	
	@Override
	public String getDescription() {
		return "Kecak Run Process Buttons. Artifact ID : " + getClass().getPackage().getImplementationTitle();
	}

	@Override
	public String getName() {
		return "Run Process Buttons";
	}

	@Override
	public String getVersion() {
		PluginManager pluginManager = (PluginManager) AppUtil.getApplicationContext().getBean("pluginManager");
		ResourceBundle resourceBundle = pluginManager.getPluginMessageBundle(getClassName(), "/messages/BuildNumber");
		String buildNumber = resourceBundle.getString("buildNumber");
		return buildNumber;
	}

	public String getFormBuilderCategory() {
		return "Kecak";
	}

	public int getFormBuilderPosition() {
		return 100;
	}

	public String getFormBuilderIcon() {
		return null;
	}

}
