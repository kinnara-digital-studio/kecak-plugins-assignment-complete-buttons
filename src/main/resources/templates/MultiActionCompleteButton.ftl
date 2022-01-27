<#if element.properties.readonly! != 'true'>
    <#list options as option>
        <div class="form-cell" ${elementMetaData}>
            <label style="padding-bottom: 10px;">
                <button id="${elementParamName}_${option.value}" name="${elementParamName}" class="form-button ${option.classStyle!}" type="submit" value="${option.value!}" grouping="${option.grouping!?html}">
                    ${option.label!}
                </button>
            </label>
        </div>
    </#list>
</#if>