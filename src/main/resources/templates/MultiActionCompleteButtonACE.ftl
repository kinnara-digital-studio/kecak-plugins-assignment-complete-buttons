

<#if element.properties.readonly! != 'true'>
    <#list element.properties.options as option>
        <div class="form-cell" ${elementMetaData}>
            <#if option.hasPermission! == 'true'>
                <label style="padding-bottom: 10px;">
                    <button type="button" class="${option.classStyle!}" grouping="${option.grouping!?html}" data-toggle="modal" data-target="#${option.actionType!}">
                    	${option.label!}
                    </button>
                </label>
                
                <div class="modal fade" id="${option.actionType!}" tabindex="-1" role="dialog" aria-labelledby="myModalLabel" aria-hidden="true">
				    <div class="modal-dialog">
				        <div class="modal-content">
				            <div class="modal-header">
				                Confirmation
				            </div>
				            <div class="modal-body">
				                ${option.confirmationMessage!}
				            </div>
				            <div class="modal-footer">
				                <button name="${elementParamName}_cancel" type="button" class="btn btn-default" data-dismiss="modal">Cancel</button>
				                <button id="${elementParamName}" name="${elementParamName}" type="submit" value="${option.value!}" class="form-button btn btn-danger btn-ok">Confirm</button>
				            </div>
				        </div>
				    </div>
				</div>
				<script>
					$("[name=${elementParamName}_cancel]").on('click',function(){
						setTimeout(function () {
					        $.unblockUI();
					    }, 0);
					});
				</script>
            </#if>
        </div>
    </#list>
</#if>