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
;; package org.allbinary.business.user.modules.configuration

(ns UserConfiguration (:require-macros [JR]))

(JR/register 'UserConfiguration nil '[UserConfigurationInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :userEmailConfigurationInterface nil)
  (JR/fdefault this :timeCreated nil)
  (JR/fdefault this :timeLastModified nil)
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        (JR/fset this :userEmailConfigurationInterface (UserEmailConfiguration/jnew_0))
        (JR/fset this :timeCreated (TimeCreated/jnew_1 0))
        (JR/fset this :timeLastModified (TimeLastModified/jnew_1 0)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'UserConfiguration)] (jinit_0 o) o))

    
(defn jinit_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
    nil (jinitfields this)
        (JR/fset this :userEmailConfigurationInterface (UserEmailConfiguration/jnew_1 @l_hashMap))
        (JR/fset this :timeCreated (TimeCreated/jnew_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :TIMECREATED))))
        (JR/fset this :timeLastModified (TimeLastModified/jnew_1 (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/scall 'EntryData :jm_getInstance_0) :LASTMODIFIED)))))
  this)

(defn jnew_1 [p_hashMap ]
  (let [o (JR/alloc 'UserConfiguration)] (jinit_1 o p_hashMap) o))

    
(defn jm_getUserEmailConfigurationInterface_0 [this]
  (let []
        (JR/fget this :userEmailConfigurationInterface)))

    
(defn jm_setUserEmailConfigurationInterface_1 [this p_userEmailConfigurationInterface]
  (let [ l_userEmailConfigurationInterface (volatile! p_userEmailConfigurationInterface)]
        (JR/fset this :userEmailConfigurationInterface @l_userEmailConfigurationInterface)))
(JR/signature 'UserConfiguration :jm_setUserEmailConfigurationInterface_1 "Lorg/allbinary/logic/communication/smtp/configuration/user/UserEmailConfigurationInterface;" 'jm_setUserEmailConfigurationInterface_1)

    
(defn jm_getTimeCreated_0 [this]
  (let []
        (JR/fget this :timeCreated)))

    
(defn jm_getTimeLastModified_0 [this]
  (let []
        (JR/fget this :timeLastModified)))

    
(defn jm_setTimeCreated_1 [this p_timeCreated]
  (let [ l_timeCreated (volatile! p_timeCreated)]
        (JR/fset this :timeCreated @l_timeCreated)))
(JR/signature 'UserConfiguration :jm_setTimeCreated_1 "Lorg/allbinary/business/time/created/TimeCreated;" 'jm_setTimeCreated_1)

    
(defn jm_setTimeLastModified_1 [this p_timeLastModified]
  (let [ l_timeLastModified (volatile! p_timeLastModified)]
        (JR/fset this :timeLastModified @l_timeLastModified)))
(JR/signature 'UserConfiguration :jm_setTimeLastModified_1 "Lorg/allbinary/business/time/modified/TimeLastModified;" 'jm_setTimeLastModified_1)



