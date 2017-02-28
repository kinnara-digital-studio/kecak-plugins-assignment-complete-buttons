package com.kecakPlugin.submitPlugin;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Map;

import org.joget.apps.app.service.AppUtil;
import org.joget.apps.datalist.model.DataList;
import org.joget.apps.datalist.model.DataListFilterQueryObject;
import org.joget.apps.datalist.model.DataListFilterTypeDefault;
import org.joget.plugin.base.PluginManager;
import org.joget.workflow.util.WorkflowUtil;

public class SelectBoxDataListFilterPlugin extends DataListFilterTypeDefault{
	
	@SuppressWarnings("unchecked")
	public String getTemplate(DataList datalist, String name, String label) {
		// TODO Auto-generated method stub9
		PluginManager pluginManager = (PluginManager) AppUtil.getApplicationContext().getBean("pluginManager");
        @SuppressWarnings("rawtypes")
		Map dataModel = new HashMap();
        dataModel.put("name", datalist.getDataListEncodedParamName(DataList.PARAMETER_FILTER_PREFIX+name));
        dataModel.put("label", label);
        dataModel.put("value", getValue(datalist, name, getPropertyString("defaultValue")));
        Object columns = getProperty("options");
        Collection<Map> options = new ArrayList<Map>();
        if (columns != null) {
            for (Object colObj : (Object[]) columns) {
                options.add((Map)colObj);
            }
        }
        dataModel.put("options", options);
        dataModel.put("optionsBinder", (Map) getProperty("optionsBinder"));
        dataModel.put("multiple", getValue(datalist, name, getPropertyString("multiple")));
        return pluginManager.getPluginFreeMarkerTemplate(dataModel, getClassName(), "/templates/SelectBoxDataListFilterPlugin.ftl", null);
	}

	public DataListFilterQueryObject getQueryObject(DataList datalist, String name) {
		// TODO Auto-generated method stub
		DataListFilterQueryObject queryObject = new DataListFilterQueryObject();
        String value = getValue(datalist, name, getPropertyString("defaultValue"));
        if (datalist != null && datalist.getBinder() != null && value != null && !value.isEmpty()) {
            queryObject.setQuery("lower(" + datalist.getBinder().getColumnName(name) + ") like lower(?)");
            queryObject.setValues(new String[]{'%' + value + '%'});

            return queryObject;
        }
        return null;
	}

	public String getClassName() {
		// TODO Auto-generated method stub
		return this.getClass().getName();
	}

	public String getLabel() {
		// TODO Auto-generated method stub
		return "Select Box";
	}

	public String getPropertyOptions() {
		// TODO Auto-generated method stub
		return AppUtil.readPluginResource(getClass().getName(), "/properties/SelectBoxDataListFilterPlugin.json", null, true, "messages/SelectBoxDataListFilterPlugin");
	}

	public String getDescription() {
		// TODO Auto-generated method stub
		return "Data List Filter Type - Text Field";
	}

	public String getName() {
		// TODO Auto-generated method stub
		return "Select Box Data List Filter Plugin";
	}

	public String getVersion() {
		// TODO Auto-generated method stub
		return "1.0.0";
	}
	
}
