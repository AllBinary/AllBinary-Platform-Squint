;;
;; AllBinary Open License Version 1
;; Copyright (c) 2011 AllBinary
;; 
;; By agreeing to this license you and any business entity you represent are
;; legally bound to the AllBinary Open License Version 1 legal agreement.
;; 
;; You may obtain the AllBinary Open License Version 1 legal agreement from
;; AllBinary or the root directory of AllBinary's AllBinary Platform repository.
;; 
;; Created By: Travis Berthelot
;;  
;; Generated Code Do Not Modify
;; package bundle.input.automation

(ns InputAutomationBundleActivator (:require-macros [JR]))

(JR/register 'InputAutomationBundleActivator nil '[BundleActivator InputAutomationBundleActivatorListenerInterface])

(def jsv_moduleManagementThread (atom nil))
(def jsv_bundleContext (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_moduleManagementThread [] (JR/ensure-init jclinit-state jclinit) @jsv_moduleManagementThread)
(defn jstatic_set_moduleManagementThread [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_moduleManagementThread v))
(defn jstatic_bundleContext [] (JR/ensure-init jclinit-state jclinit) @jsv_bundleContext)
(defn jstatic_set_bundleContext [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_bundleContext v))

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'InputAutomationBundleActivator)] (jinit_0 o) o))

    
(defn jm_getBundleContext_0 []
  (let [this nil]
        (InputAutomationBundleActivator/jstatic_bundleContext)))

    
(defn jm_start_1 [this p_bundleContext]
  (let [ l_bundleContext (volatile! p_bundleContext) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :START))
            (InputAutomationBundleActivator/jstatic_set_bundleContext @l_bundleContext)
            (InputAutomationBundleActivator/jstatic_set_moduleManagementThread (JR/jvm-new java.lang.Thread (InputAutomationNewBundleRunnable/jnew_1 this)))
            (JR/invoke (InputAutomationBundleActivator/jstatic_moduleManagementThread) :jm_start_0)
            (JR/scall 'InputAutomationJFrame :jm_create_1 this))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this (JR/fget (JR/fget this :commonStrings) :START) @l_e)
            (JR/jthrow @l_e)) :else (throw jt)))))))
(JR/signature 'InputAutomationBundleActivator :jm_start_1 "Lorg/osgi/framework/BundleContext;" 'jm_start_1)

    
(defn jm_registerAsService_0 [this]
  (let []
        (JR/scall 'OSGIActivatorUtil :jm_registerAsService_3 (InputAutomationBundleActivator/jm_getBundleContext_0) (JR/scall 'InputAutomationServiceFactory :jm_getInstance_0) (JR/invoke (JR/class-literal 'InputAutomationConfigurationModuleChangeListener) :jm_getName_0))
        (JR/scall 'OSGIActivatorUtil :jm_registerAsService_3 (InputAutomationBundleActivator/jm_getBundleContext_0) (JR/scall 'InputAutomationServiceFactory :jm_getInstance_0) (JR/invoke (JR/class-literal 'InputAutomationRobotChangeListener) :jm_getName_0))))

    
(defn jm_useServices_0 [this]
  (let []
        (JR/invoke (InputAutomationRobotServiceConsumer/jnew_1 (InputAutomationBundleActivator/jm_getBundleContext_0)) :jm_process_0)
        (JR/invoke (InputAutomationModuleServiceConsumer/jnew_1 (InputAutomationBundleActivator/jm_getBundleContext_0)) :jm_process_0)))

    
(defn jm_stop_1 [this p_context]
  (let [ l_context (volatile! p_context)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "stop")
        (if (some? (JR/scall 'InputAutomationJFrame :jm_getInstance_0))
            (do
            (JR/scall 'InputAutomationJFrame :jm_destroy_0))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Nothing to stop" this "stop")))))
(JR/signature 'InputAutomationBundleActivator :jm_stop_1 "Lorg/osgi/framework/BundleContext;" 'jm_stop_1)



