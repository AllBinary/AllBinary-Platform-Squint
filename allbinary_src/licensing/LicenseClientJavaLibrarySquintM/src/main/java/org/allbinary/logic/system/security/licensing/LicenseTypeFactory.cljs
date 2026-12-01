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

(ns LicenseTypeFactory (:require-macros [JR]))

(JR/register 'LicenseTypeFactory nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (LicenseTypeFactory/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :UNKNOWN nil)
  (JR/fdefault this :DEMO nil)
  (JR/fdefault this :NORMAL nil)
    (JR/fset this :UNKNOWN (LicenseType/jnew_1 (JR/fget (JR/scall 'CommonStrings :jm_getInstance_0) :UNKNOWN)))
    (JR/fset this :DEMO (LicenseType/jnew_1 "Demo"))
    (JR/fset this :NORMAL (LicenseType/jnew_1 "Normal"))
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'LicenseTypeFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (LicenseTypeFactory/jstatic_instance)))

    
(defn jm_getInstance_1 [this p_name]
  (let [ l_name (volatile! p_name)](JR/method
        (if (== (JR/invoke (JR/invoke (JR/fget this :DEMO) :jm_getName_0) :jm_compareTo_1 @l_name) 0)
            (do
            (JR/jreturn (JR/fget this :DEMO)))
            (if (== (JR/invoke (JR/invoke (JR/fget this :NORMAL) :jm_getName_0) :jm_compareTo_1 @l_name) 0)
            (do
            (JR/jreturn (JR/fget this :NORMAL)))))
        (JR/fget this :UNKNOWN))))
(JR/signature 'LicenseTypeFactory :jm_getInstance_1 "Ljava/lang/String;" 'jm_getInstance_1)



