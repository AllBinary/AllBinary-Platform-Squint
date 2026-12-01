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
;; package org.allbinary.logic.system.hardware

(ns HardwareFactory (:require-macros [JR]))

(JR/register 'HardwareFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (HardwareFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :tsUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :tsUtil (JR/scall 'TsUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (HardwareFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'HardwareFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [this p_os]
  (let [ l_os (volatile! p_os) l_operatingSystems (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_operatingSystems (JR/scall 'OperatingSystems :jm_getInstance_0))
            (if (== (JR/invoke (JR/fget this :tsUtil) :jm_compareTo_2 (JR/invoke @l_os :jm_getName_0) (JR/fget @l_operatingSystems :ANDROID)) 0)
                (do
                (JR/jreturn (AndroidHardware/jnew_0)))
                (if (== (JR/invoke (JR/fget this :tsUtil) :jm_compareTo_2 (JR/invoke @l_os :jm_getName_0) (JR/fget @l_operatingSystems :HARMONY)) 0)
                (do
                (JR/jreturn (AndroidHardware/jnew_0)))))
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "No Hardware Imp for: ") (JR/s (JR/invoke @l_os :jm_getName_0))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Ignoring Exception Returning NoHardware" this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)
            (JR/jreturn (NoHardware/jnew_0))) :else (throw jt))))))))
(JR/signature 'HardwareFactory :jm_getInstance_1 "Lorg/allbinary/logic/system/os/GenericOperatingSystem;" 'jm_getInstance_1)



