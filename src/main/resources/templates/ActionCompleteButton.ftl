<div class="form-cell" ${elementMetaData}>
    <#if element.properties.readonly! != 'true'>
        <div class="form-cell-value" id="${elementParamName!}${element.properties.elementUniqueKey!}">
            <#list element.properties.options as option>
                <label style="padding-bottom: 10px;">
                    <button id="${elementParamName}" name="${elementParamName}" class="${elementParamName!}${element.properties.elementUniqueKey!}" type="submit" value="${option.value!}" grouping="${option.grouping!?html}">${option.label!}</button>
                </label>
            </#list>
        </div>
    </#if>
</div>