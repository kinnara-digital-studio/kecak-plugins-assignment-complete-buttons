<div class="form-cell" ${elementMetaData}>
    <div class="form-cell-value" id="${elementParamName!}${element.properties.elementUniqueKey!}">
	    <#if (element.properties.readonly! != 'true') >
	    	<label style="padding-bottom: 10px;">
	    		<span class="form-cell-validator">${decoration}</span><#if error??> <span class="form-error-message">${error}</span></#if>
	    		<button id="${elementParamName}" name="${elementParamName}" class="${elementParamName!}${element.properties.elementUniqueKey!}" type="submit" value="${element.properties.label!}">${element.properties.label!}</button>
	    	</label>
		<#else>
			<label>
				${element.properties.label!}
			</label>
		</#if>
    </div>
    
    <#-- 
    <script>
	    $(document).ready( function(){
			<#if (element.properties.confirmationMessage?? && element.properties.confirmationMessage! != "")>
		    	$(".${elementParamName}${element.properties.elementUniqueKey!}").click(function() {
		    		return confirm("${element.properties.confirmationMessage}");
		    	});
	    	</#if>
	    });
    </script>
    -->
</div>