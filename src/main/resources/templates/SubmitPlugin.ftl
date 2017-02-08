<div class="form-cell" ${elementMetaData}>
	<label class="label">${element.properties.label} <span class="form-cell-validator">${decoration}</span><#if error??> <span class="form-error-message">${error}</span></#if></label>
    <div class="form-cell-value" id="${elementParamName!}${element.properties.elementUniqueKey!}">
    <#list element.properties.options as option>
    <#if (element.properties.readonly! != 'true' && element.properties.readonlyLabel! != 'true') >
    	<label>
    		<button type="submit" value="${option.value!}">${option.label!}</button>
    	</label>
    </#if>
    </#list>
    </div>
    
    <script>
	    $(document).ready( function(){
	        $("input#assignmentComplete").remove();
	    });
    </script>
</div>