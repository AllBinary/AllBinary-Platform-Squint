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

(ns LicenseUtil (:require-macros [JR]))

(JR/register 'LicenseUtil nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (LicenseUtil/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :lockObject nil)
    (JR/fset this :lockObject (SynchObject/jnew_0))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'LicenseUtil)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (LicenseUtil/jstatic_instance)))

    
(defn jm_init_0 [this]
  (let []
        nil))

    
(defn jm_isRunning_0 [this]
  (let [](JR/method
        (JR/locking (JR/fget this :lockObject)
            (JR/jreturn false)))))

    
(defn jm_setRunning_1 [this p_running]
  (let [ l_running p_running]
        (JR/locking (JR/fget this :lockObject)
            nil)))
(JR/signature 'LicenseUtil :jm_setRunning_1 "Z" 'jm_setRunning_1)

    
(defn jm_shouldWait_1 [this p_commandListener]
  (let [ l_commandListener p_commandListener]
        (JR/invoke this :jm_isRunning_0)))
(JR/signature 'LicenseUtil :jm_shouldWait_1 "Ljavax/microedition/lcdui/CommandListener;" 'jm_shouldWait_1)



