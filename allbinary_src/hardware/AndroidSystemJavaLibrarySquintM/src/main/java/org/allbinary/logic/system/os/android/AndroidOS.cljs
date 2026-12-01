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

(ns AndroidOS (:require-macros [JR]))

(JR/register 'AndroidOS 'GenericOperatingSystem '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :stringBuffer nil)
  (JR/fdefault this :DEVICE_ID nil)
  (JR/fdefault this :DEVICE_SOFTWARE_VERSION nil)
  (JR/fdefault this :LINE_1_NUMBER nil)
  (JR/fdefault this :OUYA nil)
    (JR/fset this :stringBuffer (StringMaker/jnew_0))
    (JR/fset this :DEVICE_ID "DeviceId")
    (JR/fset this :DEVICE_SOFTWARE_VERSION "DeviceSoftwareVersion")
    (JR/fset this :LINE_1_NUMBER "Line1Number")
    (JR/fset this :OUYA "ouya")
  this)

    
(defn jinit_0 [this]
  (let [ l_SDK_VERSION (volatile! nil) l_properties (volatile! nil) l_commonStrings (volatile! nil)]
    (GenericOperatingSystem/jinit_0 this) (jinitfields this)
        (vreset! l_SDK_VERSION (JR/invoke (JR/scall 'AndroidInfoFactory :jm_getInstance_0) :jm_getVersion_0))
        (if (> @l_SDK_VERSION 10)
            (do
            (JR/fset this :scalable true)))
        (vreset! l_properties (JR/scall 'AndroidSystemProperties :jm_getInstance_0))
        (vreset! l_commonStrings (JR/scall 'CommonSeps :jm_getInstance_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget this :DEVICE_ID))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/invoke @l_properties :jm_getDeviceId_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget this :DEVICE_SOFTWARE_VERSION))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/invoke @l_properties :jm_getDeviceSoftwareVersion_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget this :LINE_1_NUMBER))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/invoke @l_properties :jm_getLine1Number_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 "NetworkCountryIso")
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/invoke @l_properties :jm_getNetworkCountryIso_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 "NetworkOperator")
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/invoke @l_properties :jm_getNetworkOperator_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 "NetworkOperatorName")
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/invoke @l_properties :jm_getNetworkOperatorName_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 "NetworkType")
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_appendint_1 (JR/invoke @l_properties :jm_getNetworkType_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 "PhoneType")
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_appendint_1 (JR/invoke @l_properties :jm_getPhoneType_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 "SimCountryIso")
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/invoke @l_properties :jm_getSimCountryIso_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 "SimOperator")
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/invoke @l_properties :jm_getSimOperator_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 "SimOperatorName")
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/invoke @l_properties :jm_getSimOperatorName_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 "SimSerialNumber")
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/invoke @l_properties :jm_getSimSerialNumber_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 "SubscriberId")
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/invoke @l_properties :jm_getSubscriberId_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 "VoiceMailAlphaTag")
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/invoke @l_properties :jm_getVoiceMailAlphaTag_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 "VoiceMailNumber")
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :EQUALS))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/invoke @l_properties :jm_getVoiceMailNumber_0))
        (JR/invoke (JR/fget this :stringBuffer) :jm_append_1 (JR/fget @l_commonStrings :SPACE)))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AndroidOS)] (jinit_0 o) o))

    
(defn jm_isOverScan_0 [this]
  (let [ l_properties (volatile! nil)](JR/method
        (vreset! l_properties (JR/scall 'AndroidSystemProperties :jm_getInstance_0))
        (if (>= (JR/invoke (JR/invoke (JR/invoke @l_properties :jm_getDevice_0) :jm_toLowerCase_0) :jm_indexOf_1 (JR/fget this :OUYA)) 0)
            (do
            (JR/jreturn true)))
        false)))

    
(defn jm_getOverScanXPercent_0 [this]
  (let []
        90))

    
(defn jm_getOverScanYPercent_0 [this]
  (let []
        90))

    
(defn jm_toString_0 [this]
  (let [ l_osBuffer (volatile! nil)]
        (vreset! l_osBuffer (StringMaker/jnew_0))
        (JR/invoke @l_osBuffer :jm_append_1 (JR/invoke-super 'GenericOperatingSystem this :jm_toString_0))
        (JR/invoke @l_osBuffer :jm_append_1 (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE))
        (JR/invoke @l_osBuffer :jm_append_1 "Other System Info: \n")
        (JR/invoke @l_osBuffer :jm_append_1 (JR/to-string-of (JR/fget this :stringBuffer)))
        (JR/to-string-of @l_osBuffer)))



