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
;; package org.allbinary.logic.system.security

(ns AbKeys (:require-macros [JR]))

(JR/register 'AbKeys nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (AbKeys/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
  (JR/fdefault this :logUtil nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AbKeys/jstatic_instance)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AbKeys)] (jinit_0 o) o))

    
(defn jm_getKey_2 [this p_abeClientInformation p_keyName]
  (let [ l_abeClientInformation p_abeClientInformation l_keyName p_keyName l_e (volatile! nil)](JR/method
        (JR/locking (JR/fget this :lockObject)
            (try (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Getting Key: ") (JR/s l_keyName)) this "getKey")
                (if (or (or (or (== (JR/invoke l_keyName :jm_compareTo_1 "DirectX 8") 0) (== (JR/invoke l_keyName :jm_compareTo_1 "DirectX") 0)) (== (JR/invoke l_keyName :jm_compareTo_1 "Low Level") 0)) (== (JR/invoke l_keyName :jm_compareTo_1 "System Drivers") 0))
                    (do
                    (JR/jreturn "Temp For Input Library")))
                (JR/jreturn (JR/invoke (JR/invoke (JR/scall 'AbeLicenseInterfaceFactory :jm_getInstance_0) :jm_getLicenseInstance_1 l_abeClientInformation) :jm_getKey_1 l_keyName)))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je 'LicensingException) (do (vreset! l_e je)
                (JR/jthrow @l_e))
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Licensing Failure" this "getKey()" @l_e)
                (JR/jthrow (LicensingException/jnew_1 "Unknown License Failure"))) :else (throw jt)))))))))
(JR/signature 'AbKeys :jm_getKey_2 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;Ljava/lang/String;" 'jm_getKey_2)



