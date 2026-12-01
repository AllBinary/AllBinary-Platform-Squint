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

(ns MobileClientInformation (:require-macros [JR]))

(JR/register 'MobileClientInformation 'AbeClientInformation '[])

(def jsv_DESC (atom nil))
(def jsv_ANDROID_DESC (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_DESC [] (JR/ensure-init jclinit-state jclinit) @jsv_DESC)
(defn jstatic_set_DESC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DESC v))
(defn jstatic_ANDROID_DESC [] (JR/ensure-init jclinit-state jclinit) @jsv_ANDROID_DESC)
(defn jstatic_set_ANDROID_DESC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ANDROID_DESC v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_DESC "Mobile")
    (reset! jsv_ANDROID_DESC (str (JR/s "Android") (JR/s (MobileClientInformation/jstatic_DESC))))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_4 [this p_name p_version p_specialName p_shortName]
  (let [ l_name (volatile! p_name) l_version (volatile! p_version) l_specialName (volatile! p_specialName) l_shortName (volatile! p_shortName) l_string (volatile! nil) l_number (volatile! nil) l_commonStrings (volatile! nil)]
        (AbeClientInformation/jinit_4 this @l_name @l_version (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 @l_specialName) :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)) :jm_append_1 (JR/invoke (JR/scall 'PartnerIdentifierFileUtil :jm_getInstance_0) :jm_get_0))) @l_shortName) (jinitfields this)
        (vreset! l_string (JR/invoke this :jm_getSpecialName_0))
        (vreset! l_number (JR/invoke @l_string :jm_substring_1 (int (JR/unchecked-subtract (JR/slength @l_string) 1))))
        (if (nil? (java.lang.Integer/getInteger @l_number))
            (do
            (JR/invoke this :jm_setHardSale_1 false)))
        (vreset! l_commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
        (if (JR/invoke this :jm_isHardSale_0)
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Use Hard Coded Selling" this (JR/fget @l_commonStrings :CONSTRUCTOR)))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Don't Use Hard Coded Selling" this (JR/fget @l_commonStrings :CONSTRUCTOR)))))
  this)

(defn jnew_4 [p_name p_version p_specialName p_shortName ]
  (let [o (JR/alloc 'MobileClientInformation)] (jinit_4 o p_name p_version p_specialName p_shortName) o))

    
(defn jm_toHashtable_0 [this]
  (let [ l_hashtable (volatile! nil) l_registrationConfiguration (volatile! nil)]
        (vreset! l_hashtable (JR/invoke-super 'AbeClientInformation this :jm_toHashtable_0))
        (vreset! l_registrationConfiguration (JR/scall 'RegistrationConfiguration :jm_getInstance_0))
        (JR/invoke @l_hashtable :jm_put_2 (JR/fget @l_registrationConfiguration :NAME) (JR/invoke @l_registrationConfiguration :jm_getRegistrationCode_0))
        @l_hashtable))



