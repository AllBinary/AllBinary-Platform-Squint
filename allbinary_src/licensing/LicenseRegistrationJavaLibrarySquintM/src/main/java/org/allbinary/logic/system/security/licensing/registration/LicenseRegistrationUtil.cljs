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
;; package org.allbinary.logic.system.security.licensing.registration

(ns LicenseRegistrationUtil (:require-macros [JR]))

(JR/register 'LicenseRegistrationUtil nil '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (SynchObject/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'LicenseRegistrationUtil)] (jinit_0 o) o))

    
(defn jm_process_2 [p_abeClientInformation p_registrationId]
  (let [this nil l_abeClientInformation p_abeClientInformation l_registrationId p_registrationId l_commonStrings (volatile! nil) l_registrationConfiguration (volatile! nil) l_hashtable (volatile! nil) l_e (volatile! nil)]
        (JR/locking (LicenseRegistrationUtil/jstatic_CLASS_LOCK_OBJECT)
            (try (do
                (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
                (JR/scall 'PreLogUtil :jm_put_3 (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :START_LABEL)) (JR/s "License Registration")) "LicenseRegistrationUtil" (JR/fget @l_commonStrings :PROCESS))
                (vreset! l_registrationConfiguration (JR/scall 'RegistrationConfiguration :jm_getInstance_0))
                (JR/invoke @l_registrationConfiguration :jm_setRegistrationCode_1 l_registrationId)
                (JR/invoke @l_registrationConfiguration :jm_write_0)
                (vreset! l_hashtable (JR/invoke l_abeClientInformation :jm_toHashtable_0))
                (JR/invoke @l_hashtable :jm_put_2 (JR/fget (JR/scall 'RegistrationConfiguration :jm_getInstance_0) :NAME) l_registrationId)
                (JR/invoke @l_hashtable :jm_put_2 "message" (JR/invoke (JR/scall 'SpecialMessageUtil :jm_getInstance_0) :jm_get_0))
                (JR/invoke (XmlRpcRemoteLicenseRegistrationClient/jnew_1 l_abeClientInformation) :jm_get_1 @l_hashtable))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
                (JR/scall 'PreLogUtil :jm_putOE_4 "License Registration Exception" "LicenseRegistrationUtil" "License Registration" @l_e)) :else (throw jt))))))))



