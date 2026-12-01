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
;; package org.allbinary.logic.system.os.android

(ns AndroidOperatingSystemFactory (:require-macros [JR]))

(JR/register 'AndroidOperatingSystemFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AndroidOperatingSystemFactory/jnew_0))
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
        (AndroidOperatingSystemFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AndroidOperatingSystemFactory)] (jinit_0 o) o))

    
(defn jm_getOperatingSystemInstance_0 [this]
  (let [ l_GenericOperatingSystem (volatile! nil) l_systemProperties (volatile! nil) l_osName (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_GenericOperatingSystem nil)
            (vreset! l_systemProperties (JR/scall 'SystemProperties :jm_getInstance_0))
            (vreset! l_osName (JR/invoke @l_systemProperties :jm_getName_0))
            (if (== (JR/invoke (JR/fget this :tsUtil) :jm_compareTo_2 @l_osName (JR/fget (JR/scall 'OperatingSystems :jm_getInstance_0) :ANDROID)) 0)
                (do
                (vreset! l_GenericOperatingSystem (AndroidOS/jnew_0)))
                (do
                (if (JR/invoke (JR/scall 'OperatingSystems :jm_getInstance_0) :jm_isUnknownSpecificOSAllowed_0)
                    (do
                    (vreset! l_GenericOperatingSystem (AndroidOS/jnew_0)))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Specific Android OS Not Supported: ") (JR/s @l_osName))))))))
            (JR/jreturn @l_GenericOperatingSystem))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to get OperatingSystem returning NoOperatingSystem" this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)
            (JR/jreturn (JR/sget 'NoOperatingSystem "NO_OPERATING_SYSTEM"))) :else (throw jt))))))))



