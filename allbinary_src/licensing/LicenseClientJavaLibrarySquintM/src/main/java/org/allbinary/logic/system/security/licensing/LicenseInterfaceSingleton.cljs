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

(ns LicenseInterfaceSingleton (:require-macros [JR]))

(JR/register 'LicenseInterfaceSingleton nil '[])

(def jsv_licenseInterface (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_licenseInterface [] (JR/ensure-init jclinit-state jclinit) @jsv_licenseInterface)
(defn jstatic_set_licenseInterface [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_licenseInterface v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_licenseInterface (JR/scall 'AbeNoLicense :jm_getInstance_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'LicenseInterfaceSingleton)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (LicenseInterfaceSingleton/jstatic_licenseInterface)))

    
(defn jm_init_1 [p_licenseInterface]
  (let [this nil l_licenseInterface (volatile! p_licenseInterface)]
        (if (some? @l_licenseInterface)
            (do
            (LicenseInterfaceSingleton/jstatic_set_licenseInterface @l_licenseInterface)))))



