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

(ns AndroidSystemProperties (:require-macros [JR]))

(JR/register 'AndroidSystemProperties nil '[])

(def jsv_SINGLETON (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_SINGLETON [] (JR/ensure-init jclinit-state jclinit) @jsv_SINGLETON)
(defn jstatic_set_SINGLETON [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SINGLETON v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_SINGLETON (AndroidSystemProperties/jnew_1 (JR/invoke (JR/scall 'ResourceUtil :jm_getInstance_0) :jm_getContext_0)))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :commonStrings nil)
    (JR/fset this :commonStrings (JR/scall 'CommonStrings :jm_getInstance_0))
  this)

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AndroidSystemProperties/jstatic_SINGLETON)))

    
(defn jinit_1 [this p_context]
  (let [ l_context (volatile! p_context)]
    nil (jinitfields this)
        nil)
  this)

(defn jnew_1 [p_context ]
  (let [o (JR/alloc 'AndroidSystemProperties)] (jinit_1 o p_context) o))

    
(defn jm_getDeviceId_0 [this]
  (let []
        (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))

    
(defn jm_getDeviceSoftwareVersion_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :DISABLE)))

    
(defn jm_getLine1Number_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :DISABLE)))

    
(defn jm_getNetworkCountryIso_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :DISABLE)))

    
(defn jm_getNetworkOperator_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :DISABLE)))

    
(defn jm_getNetworkOperatorName_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :DISABLE)))

    
(defn jm_getSimCountryIso_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :DISABLE)))

    
(defn jm_getSimOperator_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :DISABLE)))

    
(defn jm_getSimOperatorName_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :DISABLE)))

    
(defn jm_getSimSerialNumber_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :DISABLE)))

    
(defn jm_getSubscriberId_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :DISABLE)))

    
(defn jm_getVoiceMailAlphaTag_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :DISABLE)))

    
(defn jm_getVoiceMailNumber_0 [this]
  (let []
        (JR/fget (JR/fget this :commonStrings) :DISABLE)))

    
(defn jm_getNetworkType_0 [this]
  (let []
        (int (JR/unchecked-negate (JR/c2i 1)))))

    
(defn jm_getPhoneType_0 [this]
  (let []
        (int (JR/unchecked-negate (JR/c2i 1)))))

    
(defn jm_getBoard_0 [this]
  (let []
        (JR/sget 'Build "BOARD")))

    
(defn jm_getBrand_0 [this]
  (let []
        (JR/sget 'Build "BRAND")))

    
(defn jm_getDevice_0 [this]
  (let []
        (JR/sget 'Build "DEVICE")))

    
(defn jm_getFingerprint_0 [this]
  (let []
        (JR/sget 'Build "FINGERPRINT")))

    
(defn jm_getHost_0 [this]
  (let []
        (JR/sget 'Build "HOST")))

    
(defn jm_getId_0 [this]
  (let []
        (JR/sget 'Build "ID")))

    
(defn jm_getModel_0 [this]
  (let []
        (JR/sget 'Build "MODEL")))

    
(defn jm_getProduct_0 [this]
  (let []
        (JR/sget 'Build "PRODUCT")))

    
(defn jm_getTags_0 [this]
  (let []
        (JR/sget 'Build "TAGS")))

    
(defn jm_getTime_0 [this]
  (let []
        (JR/sget 'Build "TIME")))

    
(defn jm_getType_0 [this]
  (let []
        (JR/sget 'Build "TYPE")))

    
(defn jm_getUser_0 [this]
  (let []
        (JR/sget 'Build "USER")))



