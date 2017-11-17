<div class="form-cell" ${elementMetaData}>
	<label class="label">${element.properties.label} <span class="form-cell-validator">${decoration}</span><#if error??> <span class="form-error-message">${error}</span></#if></label>
    <div class="form-cell-value" id="${elementParamName!}${element.properties.elementUniqueKey!}">
    
    <#list element.properties.options as option>
	    <#if (element.properties.readonly! != 'true') >
	    	<label style="padding-bottom: 10px;">
	    		<button id="${elementParamName}" name="${elementParamName}" class="${elementParamName!}${element.properties.elementUniqueKey!}" type="submit" value="${option.value!}" grouping="${option.grouping!?html}">${option.label!}</button>
	    	</label>
		<#else>
			<#if option.value! == value>
			<label>
				${option.label}
			</label>
			</#if>
		</#if>
    </#list>
    </div>
    
    <script>
	    $(document).ready( function(){
	        
	    <#if (element.properties.readonly! != 'true')>
	    	//$("input#assignmentComplete").remove();
	    	$("div#section-actions").remove();
	    </#if>
	        
	    <#if (element.properties.controlField?? && element.properties.controlField! != "")>
	    	var target = $(this).find('div#${elementParamName!}${element.properties.elementUniqueKey!}');
	    	
	    	$('body').off("change", '[name="${element.properties.controlField}"]', showHide_${element.properties.elementUniqueKey!});
	    	$('body').on("change", '[name="${element.properties.controlField}"]', showHide_${element.properties.elementUniqueKey!});
	        showHide_${element.properties.elementUniqueKey!}();
	        
	        function showHide_${element.properties.elementUniqueKey!}() {
	        	var controlValues = getValues_${element.properties.elementUniqueKey!}("${element.properties.controlField}");
		    	$(target).find("button").each(function(){
		                var option = $(this);
		                var label = $(option).parent();
		                if ($(option).attr("grouping") == "" || $.inArray($(option).attr("grouping"), controlValues) > -1) {
		                    $(label).show();
		                } else {
		                    $(label).hide();
		                }
		            });
	        };
	        
	       	function getValues_${element.properties.elementUniqueKey!}(name) {
		        //get enabled input field oni
		        var el = $('[name='+name+']').filter("input[type=hidden]:not([disabled=true]), :enabled, [disabled=false]");
		        var values = new Array();
		        
		        if ($(el).is("select")) {
		            el = $(el).find("option:selected");
		        } else if ($(el).is("input[type=checkbox], input[type=radio]")) {
		            el = $(el).filter(":checked");
		        } 
		        
		        $(el).each(function() {
		            values.push($(this).val());
		        });
		        
		        return values;
	    	}
    	</#if>
			
	    	$(".${elementParamName}${element.properties.elementUniqueKey!}").click(function() {
	    		var label = $(this).text();
	    		var value = this.value;
	    		<#if element.properties.autofill?? && element.properties.autofill == "true">
	    		$("#${element.properties.autofillField}").val(value);
	    		</#if>
	    		<#if (element.properties.confirmationMessage?? && element.properties.confirmationMessage! != "")>
	    			return confirm(`${element.properties.confirmationMessage}`);
    			<#else>
    				return true;
	    		</#if>
	    	});
	    	
	    });
    </script>
</div>