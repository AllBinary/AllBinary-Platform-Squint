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
;; package org.allbinary.business.user

(ns CreateUserFactory (:require-macros [JR]))

(JR/register 'CreateUserFactory nil '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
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
  (let [o (JR/alloc 'CreateUserFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_1 [p_hashMap]
  (let [this nil l_hashMap (volatile! p_hashMap) l_roleString (volatile! nil) l_role (volatile! nil)]
        (if (some? @l_hashMap)
            (do
            (vreset! l_roleString (JR/invoke @l_hashMap :jm_get_1 (JR/to-string-of (JR/sget 'UserRoleData "NAME"))))
            (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_roleString))
                (do
                (vreset! l_role (JR/scall 'UserRoleB :jm_getRole_1 @l_roleString))
                (JR/invoke (JR/invoke @l_role :jm_getUserFactory_0) :jm_getInstance_1 @l_hashMap))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception "No Role Specified")))))
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Null HashMap"))))))



