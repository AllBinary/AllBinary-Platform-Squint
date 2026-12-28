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
;; package org.allbinary.logic.system.os

(ns OperatingSystemFactory (:require-macros [JR]))

(JR/register 'OperatingSystemFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (OperatingSystemFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :genericOperatingSystem nil)
  (JR/fdefault this :hasDetected false)
    (JR/fset this :lockObject (JR/jvm-new java.lang.Object))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :genericOperatingSystem (JR/sget 'NoOperatingSystem "NO_OPERATING_SYSTEM"))
    (JR/fset this :hasDetected false)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (OperatingSystemFactory/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'OperatingSystemFactory)] (jinit_0 o) o))

    
(defn jm_getOperatingSystemInstance_0 [this]
  (let [ l_commonStrings (volatile! nil) l_systemProperties (volatile! nil) l_osName (volatile! nil) l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
            (try (do
                (vreset! l_systemProperties (JR/scall 'SystemProperties :jm_getInstance_0))
                (vreset! l_osName (JR/invoke @l_systemProperties :jm_getName_0))
                (if (not (JR/fget this :hasDetected))
                    (do
                    (JR/fset this :hasDetected true)
                    (if (>= (JR/invoke @l_osName :jm_indexOf_1 (JR/fget (JR/scall 'OperatingSystems :jm_getInstance_0) :ANDROID)) 0)
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Found a Android OS" this (JR/fget @l_commonStrings :GET_INSTANCE))
                        (JR/fset this :genericOperatingSystem (JR/invoke (JR/scall 'AndroidOperatingSystemFactory :jm_getInstance_0) :jm_getOperatingSystemInstance_0))
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Operating System Info: ") :jm_append_1 (JR/to-string-of (JR/fget this :genericOperatingSystem)))) this (JR/fget @l_commonStrings :GET_INSTANCE)))
                        (if (>= (JR/invoke @l_osName :jm_indexOf_1 (JR/fget (JR/scall 'OperatingSystems :jm_getInstance_0) :HARMONY)) 0)
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Found a Harmony OS" this (JR/fget @l_commonStrings :GET_INSTANCE))
                        (JR/fset this :genericOperatingSystem (JR/invoke (JR/scall 'AndroidOperatingSystemFactory :jm_getInstance_0) :jm_getOperatingSystemInstance_0))
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "Operating System Info: ") :jm_append_1 (JR/to-string-of (JR/fget this :genericOperatingSystem)))) this (JR/fget @l_commonStrings :GET_INSTANCE)))
                        (do
                        (JR/jthrow (JR/jvm-new java.lang.Exception (JR/to-string-of (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "OS Not Supported: ") :jm_append_1 @l_osName))))))))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/fset this :genericOperatingSystem (JR/sget 'NoOperatingSystem "NO_OPERATING_SYSTEM"))
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget @l_commonStrings :EXCEPTION) this (JR/fget @l_commonStrings :GET_INSTANCE) @l_e)) :else (throw jt)))))
            (JR/jreturn (JR/fget this :genericOperatingSystem))))))



