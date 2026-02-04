package com.kinnarastudio.kecakplugins.assignmentcompletebuttons;

import java.util.ArrayList;
import java.util.Collection;

import com.kinnarastudio.kecakplugins.assignmentcompletebuttons.datalist.action.CompleteAssignmentDataListAction;
import com.kinnarastudio.kecakplugins.assignmentcompletebuttons.form.button.MultiActionCompleteButton;
import org.osgi.framework.BundleActivator;
import org.osgi.framework.BundleContext;
import org.osgi.framework.ServiceRegistration;

public class Activator implements BundleActivator {

    protected Collection<ServiceRegistration> registrationList;

    public void start(BundleContext context) {
        registrationList = new ArrayList<>();

        //Register plugin here
//        registrationList.add(context.registerService(SubmitButtons.class.getName(), new SubmitButtons(), null));
        registrationList.add(context.registerService(CompleteAssignmentDataListAction.class.getName(), new CompleteAssignmentDataListAction(), null));
        registrationList.add(context.registerService(MultiActionCompleteButton.class.getName(), new MultiActionCompleteButton(), null));
    }

    public void stop(BundleContext context) {
        for (ServiceRegistration registration : registrationList) {
            registration.unregister();
        }
    }
}