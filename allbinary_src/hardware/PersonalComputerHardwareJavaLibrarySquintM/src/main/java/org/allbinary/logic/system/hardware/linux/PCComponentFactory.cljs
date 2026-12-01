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
;; package org.allbinary.logic.system.hardware.linux

(ns PCComponentFactory (:require-macros [JR]))

(JR/register 'PCComponentFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (PCComponentFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :componentFactory nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :componentFactory (JR/scall 'ComponentFactory :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (PCComponentFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'PCComponentFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [this p_component p_componentData]
  (let [ l_component (volatile! p_component) l_componentData (volatile! p_componentData) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (some? @l_component)
                (do
                (if (== (JR/invoke @l_component :jm_compareTo_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :ETHERNET))) 0)
                    (do
                    (JR/jreturn (Ethernet/jnew_1 @l_componentData)))
                    (if (== (JR/invoke @l_component :jm_compareTo_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :BRIDGE))) 0)
                    (do
                    (JR/jreturn (Bridge/jnew_1 @l_componentData)))
                    (if (== (JR/invoke @l_component :jm_compareTo_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :IDE))) 0)
                    (do
                    (JR/jreturn (HardDriveController/jnew_1 @l_componentData)))
                    (if (== (JR/invoke @l_component :jm_compareTo_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :MULTIMEDIA))) 0)
                    (do
                    (JR/jreturn (Media/jnew_1 @l_componentData)))
                    (if (== (JR/invoke @l_component :jm_compareTo_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :SCSI))) 0)
                    (do
                    (JR/jreturn (HardDriveController/jnew_1 @l_componentData)))
                    (if (== (JR/invoke @l_component :jm_compareTo_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :USB))) 0)
                    (do
                    (JR/jreturn (Usb/jnew_1 @l_componentData)))
                    (if (== (JR/invoke @l_component :jm_compareTo_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :VGA))) 0)
                    (do
                    (JR/jreturn (Video/jnew_1 @l_componentData)))
                    (if (== (JR/invoke @l_component :jm_compareTo_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :PCI))) 0)
                    (do
                    (JR/jreturn (PCI/jnew_1 @l_componentData)))))))))))))
            (JR/jreturn (Unknown/jnew_1 @l_componentData)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :FACTORYERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jreturn (Unknown/jnew_1 (JR/fget @l_commonStrings :EXCEPTION)))) :else (throw jt))))))))
(JR/signature 'PCComponentFactory :jm_getInstance_2 "Ljava/lang/String;Ljava/lang/String;" 'jm_getInstance_2)

    
(defn jm_getComponentType_1 [this p_component]
  (let [ l_component (volatile! p_component)](JR/method
        (if (>= (JR/invoke @l_component :jm_indexOf_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :ETHERNET))) 0)
            (do
            (JR/jreturn (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :ETHERNET))))
            (if (>= (JR/invoke @l_component :jm_indexOf_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :BRIDGE))) 0)
            (do
            (JR/jreturn (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :BRIDGE))))
            (if (>= (JR/invoke @l_component :jm_indexOf_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :IDE))) 0)
            (do
            (JR/jreturn (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :IDE))))
            (if (>= (JR/invoke @l_component :jm_indexOf_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :MULTIMEDIA))) 0)
            (do
            (JR/jreturn (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :MULTIMEDIA))))
            (if (>= (JR/invoke @l_component :jm_indexOf_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :SCSI))) 0)
            (do
            (JR/jreturn (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :SCSI))))
            (if (>= (JR/invoke @l_component :jm_indexOf_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :USB))) 0)
            (do
            (JR/jreturn (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :USB))))
            (if (>= (JR/invoke @l_component :jm_indexOf_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :VGA))) 0)
            (do
            (JR/jreturn (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :VGA))))
            (if (== (JR/invoke @l_component :jm_compareTo_1 (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :PCI))) 0)
            (do
            (JR/jreturn (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :PCI))))))))))))
        (JR/to-string-of (JR/fget (JR/fget this :componentFactory) :UNKNOWN)))))
(JR/signature 'PCComponentFactory :jm_getComponentType_1 "Ljava/lang/String;" 'jm_getComponentType_1)



