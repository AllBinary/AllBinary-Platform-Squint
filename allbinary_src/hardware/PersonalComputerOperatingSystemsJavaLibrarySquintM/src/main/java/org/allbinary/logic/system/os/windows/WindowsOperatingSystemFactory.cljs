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
;; package org.allbinary.logic.system.os.windows

(ns WindowsOperatingSystemFactory (:require-macros [JR]))

(JR/register 'WindowsOperatingSystemFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (WindowsOperatingSystemFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (WindowsOperatingSystemFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'WindowsOperatingSystemFactory)] (jinit_0 o) o))

    
(defn jm_getOperatingSystemInstance_0 [this]
  (let [ l_operatingSystems (volatile! nil) l_osName (volatile! nil) l_operatingSystemInterface (volatile! nil) l_commonStrings (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_operatingSystems (JR/scall 'OperatingSystems :jm_getInstance_0))
            (vreset! l_osName (JR/invoke (JR/scall 'SystemProperties :jm_getInstance_0) :jm_getName_0))
            (vreset! l_operatingSystemInterface nil)
            (if (== (JR/invoke @l_osName :jm_compareTo_1 (JR/fget @l_operatingSystems :WINDOWS_NT)) 0)
                (do
                (vreset! l_operatingSystemInterface (WindowsOS/jnew_0)))
                (if (== (JR/invoke @l_osName :jm_compareTo_1 (JR/fget @l_operatingSystems :WINDOWS_10)) 0)
                (do
                (vreset! l_operatingSystemInterface (WindowsOS/jnew_0)))
                (if (== (JR/invoke @l_osName :jm_compareTo_1 (JR/fget @l_operatingSystems :WINDOWS_11)) 0)
                (do
                (vreset! l_operatingSystemInterface (WindowsOS/jnew_0)))
                (if (== (JR/invoke @l_osName :jm_compareTo_1 (JR/fget @l_operatingSystems :WINDOWS2000)) 0)
                (do
                (vreset! l_operatingSystemInterface (WindowsOS/jnew_0)))
                (if (== (JR/invoke @l_osName :jm_compareTo_1 (JR/fget @l_operatingSystems :WINDOWS_XP)) 0)
                (do
                (vreset! l_operatingSystemInterface (WindowsOS/jnew_0)))
                (if (== (JR/invoke @l_osName :jm_compareTo_1 (JR/fget @l_operatingSystems :WINDOWS_VISTA)) 0)
                (do
                (vreset! l_operatingSystemInterface (WindowsOS/jnew_0)))
                (do
                (if (JR/invoke @l_operatingSystems :jm_isUnknownSpecificOSAllowed_0)
                    (do
                    (vreset! l_operatingSystemInterface (WindowsOS/jnew_0)))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Specific Windows OS Not Supported: ") (JR/s @l_osName)))))))))))))
            (JR/jreturn @l_operatingSystemInterface))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :FACTORYERROR))
                (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)))
            (JR/jreturn (JR/sget 'NoOperatingSystem "NO_OPERATING_SYSTEM"))) :else (throw jt))))))))



