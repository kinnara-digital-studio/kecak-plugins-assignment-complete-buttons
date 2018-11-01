<#if element.properties.readonly! != 'true'>
    <#list element.properties.options as option>
        <div class="form-cell" ${elementMetaData}>
            <#if option.hasPermission! == 'true'>
                <label style="padding-bottom: 10px;">
                    <button id="${elementParamName}" name="${elementParamName}" class="form-button ${option.classStyle!}" type="submit" value="${option.value!}" grouping="${option.grouping!?html}">${option.label!}</button>
                </label>
            </#if>
        </div>
    </#list>
</#if>