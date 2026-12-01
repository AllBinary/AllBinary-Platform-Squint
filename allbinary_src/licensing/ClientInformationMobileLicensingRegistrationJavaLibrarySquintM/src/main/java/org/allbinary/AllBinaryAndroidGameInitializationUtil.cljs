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
;; package org.allbinary

(ns AllBinaryAndroidGameInitializationUtil (:require-macros [JR]))

(JR/register 'AllBinaryAndroidGameInitializationUtil nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'AllBinaryAndroidGameInitializationUtil)] (jinit_0 o) o))

    
(defn jm_init_0 []
  (let [this nil l_resourceUtil (volatile! nil) l_androidResources (volatile! nil) l_licenseInitInfoUtil (volatile! nil)]
        (vreset! l_resourceUtil (JR/scall 'ResourceUtil :jm_getInstance_0))
        (vreset! l_androidResources (JR/scall 'AndroidResources :jm_getInstance_0))
        (vreset! l_licenseInitInfoUtil (JR/scall 'LicenseInitInfoUtil :jm_getInstance_0))
        (JR/invoke @l_resourceUtil :jm_addResource_2 (JR/fget @l_licenseInitInfoUtil :INITFILENAME) (JR/s (JR/fget (JR/fget @l_androidResources :raw) :licenseinitdata)))
        (JR/invoke @l_resourceUtil :jm_addResource_2 (JR/fget (JR/scall 'PartnerIdentifierFileUtil :jm_getInstance_0) :FILE_NAME) (JR/s (JR/fget (JR/fget @l_androidResources :raw) :partner)))
        (JR/invoke @l_resourceUtil :jm_addResource_2 (JR/fget @l_licenseInitInfoUtil :ABOUT) (JR/s (JR/fget (JR/fget @l_androidResources :raw) :about)))))



