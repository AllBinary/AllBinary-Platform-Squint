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
;; package org.allbinary.input.automation.module.osgi

(ns InputAutomationModuleBundleActivator (:require-macros [JR]))

(JR/register 'InputAutomationModuleBundleActivator nil '[BundleActivator])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :inputAutomationModuleInterface nil)
  (JR/fdefault this :serviceFactory nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/invoke this :jm_init_0))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'InputAutomationModuleBundleActivator)] (jinit_0 o) o))

    
(defn jm_init_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_getInputAutomationConfigurationModuleChangeListener_1 [this p_context]
  (let [ l_context (volatile! p_context) l_serviceReference (volatile! nil) l_inputAutomationConfigurationModuleChangeListener (volatile! nil)]
        (vreset! l_serviceReference (JR/invoke @l_context :jm_getServiceReference_1 (JR/invoke (JR/class-literal 'InputAutomationConfigurationModuleChangeListener) :jm_getName_0)))
        (if (some? @l_serviceReference)
            (do
            (vreset! l_inputAutomationConfigurationModuleChangeListener (JR/invoke @l_context :jm_getService_1 @l_serviceReference))
            (if (nil? @l_inputAutomationConfigurationModuleChangeListener)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "No Service For ServiceReference"))))
            @l_inputAutomationConfigurationModuleChangeListener)
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "No ServiceReference: ") (JR/s (JR/invoke (JR/class-literal 'InputAutomationConfigurationModuleChangeListener) :jm_getName_0))) this "addModules")
            nil))))
(JR/signature 'InputAutomationModuleBundleActivator :jm_getInputAutomationConfigurationModuleChangeListener_1 "Lorg/osgi/framework/BundleContext;" 'jm_getInputAutomationConfigurationModuleChangeListener_1)

    
(defn jm_addModules_1 [this p_context]
  (let [ l_context (volatile! p_context) l_inputAutomationConfigurationModuleChangeListener (volatile! nil) l_inputAutomationConfigurationModuleChangeEvent (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "addModules")
            (vreset! l_inputAutomationConfigurationModuleChangeListener (JR/invoke this :jm_getInputAutomationConfigurationModuleChangeListener_1 @l_context))
            (if (some? @l_inputAutomationConfigurationModuleChangeListener)
                (do
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index (JR/alen (JR/invoke this :jm_getInputAutomationModuleInterface_0))) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_inputAutomationConfigurationModuleChangeEvent (JR/scall 'InputAutomationConfigurationUtil :jm_getChangeEvent_1 (JR/aget* (JR/invoke this :jm_getInputAutomationModuleInterface_0) @l_index)))
                    (JR/invoke @l_inputAutomationConfigurationModuleChangeListener :jm_onAdd_1 @l_inputAutomationConfigurationModuleChangeEvent))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "addModules")) :else (throw jt)))))))
(JR/signature 'InputAutomationModuleBundleActivator :jm_addModules_1 "Lorg/osgi/framework/BundleContext;" 'jm_addModules_1)

    
(defn jm_registerAsService_1 [this p_bundleContext]
  (let [ l_bundleContext (volatile! p_bundleContext)]
        (JR/scall 'OSGIActivatorUtil :jm_registerAsService_3 @l_bundleContext (JR/invoke this :jm_getServiceFactory_0) (JR/invoke (JR/class-literal 'InputAutomationModuleServiceInterface) :jm_getName_0))))
(JR/signature 'InputAutomationModuleBundleActivator :jm_registerAsService_1 "Lorg/osgi/framework/BundleContext;" 'jm_registerAsService_1)

    
(defn jm_removeModules_1 [this p_context]
  (let [ l_context (volatile! p_context) l_inputAutomationConfigurationModuleChangeListener (volatile! nil) l_inputAutomationConfigurationModuleChangeEvent (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "removeModules")
            (vreset! l_inputAutomationConfigurationModuleChangeListener (JR/invoke this :jm_getInputAutomationConfigurationModuleChangeListener_1 @l_context))
            (if (some? @l_inputAutomationConfigurationModuleChangeListener)
                (do
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index (JR/alen (JR/invoke this :jm_getInputAutomationModuleInterface_0))) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_inputAutomationConfigurationModuleChangeEvent (JR/scall 'InputAutomationConfigurationUtil :jm_getChangeEvent_1 (JR/aget* (JR/invoke this :jm_getInputAutomationModuleInterface_0) @l_index)))
                    (JR/invoke @l_inputAutomationConfigurationModuleChangeListener :jm_onRemove_1 @l_inputAutomationConfigurationModuleChangeEvent))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "removeModules")) :else (throw jt)))))))
(JR/signature 'InputAutomationModuleBundleActivator :jm_removeModules_1 "Lorg/osgi/framework/BundleContext;" 'jm_removeModules_1)

    
(defn jm_start_1 [this p_context]
  (let [ l_context (volatile! p_context)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :START))
        (JR/invoke this :jm_addModules_1 @l_context)
        (JR/invoke this :jm_registerAsService_1 @l_context)))
(JR/signature 'InputAutomationModuleBundleActivator :jm_start_1 "Lorg/osgi/framework/BundleContext;" 'jm_start_1)

    
(defn jm_stop_1 [this p_context]
  (let [ l_context (volatile! p_context)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "stop")
        (JR/invoke this :jm_removeModules_1 @l_context)))
(JR/signature 'InputAutomationModuleBundleActivator :jm_stop_1 "Lorg/osgi/framework/BundleContext;" 'jm_stop_1)

    
(defn jm_getInputAutomationModuleInterface_0 [this]
  (let []
        (JR/fget this :inputAutomationModuleInterface)))

    
(defn jm_setInputAutomationModuleInterface_1 [this p_inputAutomationModuleInterface]
  (let [ l_inputAutomationModuleInterface (volatile! p_inputAutomationModuleInterface)]
        (JR/fset this :inputAutomationModuleInterface @l_inputAutomationModuleInterface)))
(JR/signature 'InputAutomationModuleBundleActivator :jm_setInputAutomationModuleInterface_1 "[Lorg/allbinary/input/automation/module/InputAutomationModuleFactoryInterface;" 'jm_setInputAutomationModuleInterface_1)

    
(defn jm_getServiceFactory_0 [this]
  (let []
        (JR/fget this :serviceFactory)))

    
(defn jm_setServiceFactory_1 [this p_serviceObject]
  (let [ l_serviceObject (volatile! p_serviceObject)]
        (JR/fset this :serviceFactory @l_serviceObject)))
(JR/signature 'InputAutomationModuleBundleActivator :jm_setServiceFactory_1 "Lorg/osgi/framework/ServiceFactory;" 'jm_setServiceFactory_1)



