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
;; package org.allbinary.business.init.db

(ns InitDbHelperFactory (:require-macros [JR]))

(JR/register 'InitDbHelperFactory nil '[])

(def jsv_CLASSNAME (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASSNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASSNAME)
(defn jstatic_set_CLASSNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASSNAME v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASSNAME "org.allbinary.business.installer.InitDbCrypted")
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
  (let [o (JR/alloc 'InitDbHelperFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_2 [p_abeClientInformation p_databaseConnectionInfoInterface]
  (let [this nil l_abeClientInformation (volatile! p_abeClientInformation) l_databaseConnectionInfoInterface (volatile! p_databaseConnectionInfoInterface) l_params (volatile! nil) l_classes (volatile! nil) l_anyType (volatile! nil)]
        (vreset! l_params (JR/anew "Object" 1 1))
        (vreset! l_classes (JR/anew "Object" 1 1))
        (JR/aset* @l_classes 0 (JR/class-literal 'DatabaseConnectionInfoInterface))
        (JR/aset* @l_params 0 @l_databaseConnectionInfoInterface)
        (vreset! l_anyType (JR/invoke (JR/scall 'AbeFactory :jm_getInstance_0) :jm_getInstance_4 @l_abeClientInformation (InitDbHelperFactory/jstatic_CLASSNAME) @l_classes @l_params))
        @l_anyType))

    
(defn jm_getInstance_1 [p_abeClientInformation]
  (let [this nil l_abeClientInformation (volatile! p_abeClientInformation) l_anyType (volatile! nil)]
        (vreset! l_anyType (JR/invoke (JR/scall 'AbeFactory :jm_getInstance_0) :jm_getInstance_4 @l_abeClientInformation (InitDbHelperFactory/jstatic_CLASSNAME) nil nil))
        @l_anyType))



