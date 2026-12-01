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

(ns AbeNoLicense (:require-macros [JR]))

(JR/register 'AbeNoLicense nil '[AbeLicenseInterface])

(def jsv_abeNoLicense (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_abeNoLicense [] (JR/ensure-init jclinit-state jclinit) @jsv_abeNoLicense)
(defn jstatic_set_abeNoLicense [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_abeNoLicense v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_abeNoLicense (AbeNoLicense/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :serverVector nil)
    (JR/fset this :serverVector (BasicArrayListD/jnew_0))
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'AbeNoLicense)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (AbeNoLicense/jstatic_abeNoLicense)))

    
(defn jm_hasKey_0 [this]
  (let []
        false))

    
(defn jm_getKey_1 [this p_keyName]
  (let [ l_keyName (volatile! p_keyName)]
        (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))
(JR/signature 'AbeNoLicense :jm_getKey_1 "Ljava/lang/String;" 'jm_getKey_1)

    
(defn jm_getLicenseId_0 [this]
  (let []
        (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))

    
(defn jm_getSpecial_0 [this]
  (let []
        (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)))

    
(defn jm_getServers_0 [this]
  (let []
        (JR/fget this :serverVector)))

    
(defn jm_isValid_0 [this]
  (let []
        false))

    
(defn jm_getLicenseType_0 [this]
  (let []
        (JR/fget (JR/scall 'LicenseTypeFactory :jm_getInstance_0) :UNKNOWN)))



