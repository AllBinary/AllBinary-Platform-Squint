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
;; package org.allbinary.logic.system.security.licensing

(ns AbeLicenseInterfaceFactory (:require-macros [JR]))

(JR/register 'AbeLicenseInterfaceFactory nil '[])

(def jsv_SINGLETON (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SINGLETON [] (JR/ensure-init jclinit-state jclinit) @jsv_SINGLETON)
(defn jstatic_set_SINGLETON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SINGLETON v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SINGLETON (AbeLicenseInterfaceFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :commonStrings nil)
  (JR/fdefault this :time 0)
  (JR/fdefault this :check false)
  (JR/fdefault this :checkPeriod 0)
  (JR/fdefault this :abeLicenseInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
    (JR/fset this :time 0)
    (JR/fset this :check false)
    (JR/fset this :checkPeriod 36000000)
    (JR/fset this :abeLicenseInterface nil)
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AbeLicenseInterfaceFactory/jstatic_SINGLETON)))

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AbeLicenseInterfaceFactory)] (jinit_0 o) o))

    
(defn jm_getLicenseInstance_1 [this p_abeClientInformation]
  (let [ l_abeClientInformation p_abeClientInformation]
        (if (AbeLicenseInterfaceFactory/jm_isTimeToGetKey_0 this)
            (do
            (AbeLicenseInterfaceFactory/jm_get_1 this l_abeClientInformation))
            (do
            (JR/fget this :abeLicenseInterface)))))
(JR/signature 'AbeLicenseInterfaceFactory :jm_getLicenseInstance_1 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;" 'jm_getLicenseInstance_1)

    
(defn jm_get_1 [this p_abeClientInformation]
  (let [ l_abeClientInformation p_abeClientInformation l_licenseClient (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Getting Keys" this (JR/fget (JR/fget this :commonStrings) :GET))
            (JR/fset this :abeLicenseInterface (JR/scall 'AbeNoLicense :jm_getInstance_0))
            (vreset! l_licenseClient (AbeLicenseClient/jnew_0))
            (JR/fset this :abeLicenseInterface (JR/invoke @l_licenseClient :jm_get_1 l_abeClientInformation))
            (if (some? (JR/fget this :abeLicenseInterface))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Default Key: ") (JR/s (JR/invoke (JR/fget this :abeLicenseInterface) :jm_getKey_1 (JR/fget (JR/scall 'AbeClientInformationData :jm_getInstance_0) :KEY)))) this (JR/fget (JR/fget this :commonStrings) :GET))))
            (JR/jreturn (JR/fget this :abeLicenseInterface)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.io.IOException) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Licensing IO Error" this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)
            (JR/jthrow (LicensingException/jnew_1 "License Server Connection Error")))
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Licensing Failure" this (JR/fget (JR/fget this :commonStrings) :GET) @l_e)
            (JR/jthrow (LicensingException/jnew_1 (str (JR/s "Unknown License Failure: ") (JR/s (JR/class-name this)))))) :else (throw jt))))))))
(JR/signature 'AbeLicenseInterfaceFactory :jm_get_1 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;" 'jm_get_1)

    
(defn jm_isTimeToGetKey_0 [this]
  (let [ l_calendar (volatile! nil) l_currentTime (volatile! nil)]
        (vreset! l_calendar (java.util.Calendar/getInstance))
        (vreset! l_currentTime (JR/invoke @l_calendar :jm_getTimeInMillis_0))
        (if (or (or (or (or (nil? (JR/fget this :abeLicenseInterface)) (JR/eq (JR/fget this :abeLicenseInterface) (JR/scall 'AbeNoLicense :jm_getInstance_0))) (not (JR/invoke (JR/fget this :abeLicenseInterface) :jm_hasKey_0))) (AbeLicenseInterfaceFactory/jm_isCheck_0 this)) (> (JR/unchecked-subtract @l_currentTime (JR/fget this :checkPeriod)) (JR/fget this :time)))
            (do
            (JR/fset this :abeLicenseInterface nil)
            (JR/fset this :time @l_currentTime)
            true)
            (do
            false))))

    
(defn jm_setCheck_1 [this p_check]
  (let [ l_check p_check]
        (JR/fset this :check l_check)))
(JR/signature 'AbeLicenseInterfaceFactory :jm_setCheck_1 "Z" 'jm_setCheck_1)

    
(defn jm_isCheck_0 [this]
  (let []
        (JR/fget this :check)))



