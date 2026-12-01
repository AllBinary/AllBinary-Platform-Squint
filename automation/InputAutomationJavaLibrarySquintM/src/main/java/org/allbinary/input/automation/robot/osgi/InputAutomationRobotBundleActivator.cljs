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
;; package org.allbinary.input.automation.robot.osgi

(ns InputAutomationRobotBundleActivator (:require-macros [JR]))

(JR/register 'InputAutomationRobotBundleActivator nil '[BundleActivator])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :inputRobotInterface nil)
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
  (let [o (JR/alloc 'InputAutomationRobotBundleActivator)] (jinit_0 o) o))

    
(defn jm_init_0 [this]
  (let []
        (JR/jthrow (JR/jvm-new java.lang.RuntimeException))))

    
(defn jm_registerAsService_1 [this p_bundleContext]
  (let [ l_bundleContext (volatile! p_bundleContext)]
        (JR/scall 'OSGIActivatorUtil :jm_registerAsService_3 @l_bundleContext (JR/invoke this :jm_getServiceFactory_0) (JR/invoke (JR/class-literal 'InputAutomationRobotServiceInterface) :jm_getName_0))))
(JR/signature 'InputAutomationRobotBundleActivator :jm_registerAsService_1 "Lorg/osgi/framework/BundleContext;" 'jm_registerAsService_1)

    
(defn jm_getInputAutomationRobotChangeListener_1 [this p_context]
  (let [ l_context (volatile! p_context) l_serviceReference (volatile! nil) l_inputAutomationRobotChangeListener (volatile! nil)]
        (vreset! l_serviceReference (JR/invoke @l_context :jm_getServiceReference_1 (JR/invoke (JR/class-literal 'InputAutomationRobotChangeListener) :jm_getName_0)))
        (if (some? @l_serviceReference)
            (do
            (vreset! l_inputAutomationRobotChangeListener (JR/invoke @l_context :jm_getService_1 @l_serviceReference))
            (if (nil? @l_inputAutomationRobotChangeListener)
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "No Service For ServiceReference"))))
            @l_inputAutomationRobotChangeListener)
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "No ServiceReference: ") (JR/s (JR/invoke (JR/class-literal 'InputAutomationRobotChangeListener) :jm_getName_0))) this "getInputAutomationRobotChangeListener")
            nil))))
(JR/signature 'InputAutomationRobotBundleActivator :jm_getInputAutomationRobotChangeListener_1 "Lorg/osgi/framework/BundleContext;" 'jm_getInputAutomationRobotChangeListener_1)

    
(defn jm_addRobots_1 [this p_context]
  (let [ l_context (volatile! p_context) l_inputAutomationRobotChangeListener (volatile! nil) l_inputAutomationRobotChangeEvent (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "addRobots")
            (vreset! l_inputAutomationRobotChangeListener (JR/invoke this :jm_getInputAutomationRobotChangeListener_1 @l_context))
            (if (some? @l_inputAutomationRobotChangeListener)
                (do
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index (JR/alen (JR/invoke this :jm_getInputRobotInterface_0))) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_inputAutomationRobotChangeEvent (JR/scall 'InputAutomationRobotUtil :jm_getChangeEvent_1 (JR/aget* (JR/invoke this :jm_getInputRobotInterface_0) @l_index)))
                    (JR/invoke @l_inputAutomationRobotChangeListener :jm_onAdd_1 @l_inputAutomationRobotChangeEvent))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "addModules")) :else (throw jt)))))))
(JR/signature 'InputAutomationRobotBundleActivator :jm_addRobots_1 "Lorg/osgi/framework/BundleContext;" 'jm_addRobots_1)

    
(defn jm_removeRobots_1 [this p_context]
  (let [ l_context (volatile! p_context) l_inputAutomationRobotChangeListener (volatile! nil) l_inputAutomationRobotChangeEvent (volatile! nil) l_index (volatile! nil) l_e (volatile! nil)]
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this "removeRobots")
            (vreset! l_inputAutomationRobotChangeListener (JR/invoke this :jm_getInputAutomationRobotChangeListener_1 @l_context))
            (if (some? @l_inputAutomationRobotChangeListener)
                (do
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index (JR/alen (JR/invoke this :jm_getInputRobotInterface_0))) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_inputAutomationRobotChangeEvent (JR/scall 'InputAutomationRobotUtil :jm_getChangeEvent_1 (JR/aget* (JR/invoke this :jm_getInputRobotInterface_0) @l_index)))
                    (JR/invoke @l_inputAutomationRobotChangeListener :jm_onRemove_1 @l_inputAutomationRobotChangeEvent))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "removeRobots")) :else (throw jt)))))))
(JR/signature 'InputAutomationRobotBundleActivator :jm_removeRobots_1 "Lorg/osgi/framework/BundleContext;" 'jm_removeRobots_1)

    
(defn jm_start_1 [this p_context]
  (let [ l_context (volatile! p_context)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/fget (JR/fget this :commonStrings) :START) this (JR/fget (JR/fget this :commonStrings) :START))
        (JR/invoke this :jm_addRobots_1 @l_context)
        (JR/invoke this :jm_registerAsService_1 @l_context)))
(JR/signature 'InputAutomationRobotBundleActivator :jm_start_1 "Lorg/osgi/framework/BundleContext;" 'jm_start_1)

    
(defn jm_stop_1 [this p_context]
  (let [ l_context (volatile! p_context)]
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Stop" this (JR/fget (JR/fget this :commonStrings) :START))
        (JR/invoke this :jm_removeRobots_1 @l_context)))
(JR/signature 'InputAutomationRobotBundleActivator :jm_stop_1 "Lorg/osgi/framework/BundleContext;" 'jm_stop_1)

    
(defn jm_getServiceFactory_0 [this]
  (let []
        (JR/fget this :serviceFactory)))

    
(defn jm_setServiceFactory_1 [this p_serviceObject]
  (let [ l_serviceObject (volatile! p_serviceObject)]
        (JR/fset this :serviceFactory @l_serviceObject)))
(JR/signature 'InputAutomationRobotBundleActivator :jm_setServiceFactory_1 "Lorg/osgi/framework/ServiceFactory;" 'jm_setServiceFactory_1)

    
(defn jm_getInputRobotInterface_0 [this]
  (let []
        (JR/fget this :inputRobotInterface)))

    
(defn jm_setInputRobotInterface_1 [this p_inputRobotInterface]
  (let [ l_inputRobotInterface (volatile! p_inputRobotInterface)]
        (JR/fset this :inputRobotInterface @l_inputRobotInterface)))
(JR/signature 'InputAutomationRobotBundleActivator :jm_setInputRobotInterface_1 "[Lorg/allbinary/input/automation/robot/InputRobotInterface;" 'jm_setInputRobotInterface_1)



