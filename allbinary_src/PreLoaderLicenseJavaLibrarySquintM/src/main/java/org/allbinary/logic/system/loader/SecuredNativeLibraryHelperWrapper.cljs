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
;; package org.allbinary.logic.system.loader

(ns SecuredNativeLibraryHelperWrapper (:require-macros [JR]))

(JR/register 'SecuredNativeLibraryHelperWrapper 'NativeLibraryHelperWrapper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :securedNativeLibraryInterface nil)
  this)

    
(defn jinit_1 [this p_securedNativeLibraryInterface]
  (let [ l_securedNativeLibraryInterface (volatile! p_securedNativeLibraryInterface)]
        (NativeLibraryHelperWrapper/jinit_1 this (JR/invoke @l_securedNativeLibraryInterface :jm_getLibraryName_0)) (jinitfields this)
        (JR/fset this :securedNativeLibraryInterface @l_securedNativeLibraryInterface))
  this)

(defn jnew_1 [p_securedNativeLibraryInterface ]
  (let [o (JR/alloc 'SecuredNativeLibraryHelperWrapper)] (jinit_1 o p_securedNativeLibraryInterface) o))

    
(defn jm_unlock_1 [this p_abeClientInformation]
  (let [ l_abeClientInformation (volatile! p_abeClientInformation)]
        (JR/invoke (JR/fget this :securedNativeLibraryInterface) :jm_unlock_1 (JR/invoke (JR/scall 'AbKeys :jm_getInstance_0) :jm_getKey_2 @l_abeClientInformation (JR/invoke (JR/fget this :securedNativeLibraryInterface) :jm_getName_0)))))
(JR/signature 'SecuredNativeLibraryHelperWrapper :jm_unlock_1 "Lorg/allbinary/logic/system/security/licensing/AbeClientInformationInterface;" 'jm_unlock_1)



