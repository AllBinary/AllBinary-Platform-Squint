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
;; package org.allbinary.business.user.role

(ns UserRole (:require-macros [JR]))

(JR/register 'UserRole nil '[java.io.Serializable])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :basicUserRole nil)
  (JR/fdefault this :userFactoryInterface nil)
  this)

    
(defn jinit_2 [this p_aBasicUserRole p_aUserFactoryInterface]
  (let [ l_aBasicUserRole (volatile! p_aBasicUserRole) l_aUserFactoryInterface (volatile! p_aUserFactoryInterface)]
    nil (jinitfields this)
        (JR/fset this :basicUserRole @l_aBasicUserRole)
        (JR/fset this :userFactoryInterface @l_aUserFactoryInterface))
  this)

(defn jnew_2 [p_aBasicUserRole p_aUserFactoryInterface ]
  (let [o (JR/alloc 'UserRole)] (jinit_2 o p_aBasicUserRole p_aUserFactoryInterface) o))

    
(defn jm_toString_0 [this]
  (let []
        (JR/to-string-of (JR/fget this :basicUserRole))))

    
(defn jm_getBasicUserRole_0 [this]
  (let []
        (JR/fget this :basicUserRole)))

    
(defn jm_getUserFactory_0 [this]
  (let []
        (JR/fget this :userFactoryInterface)))

    
(defn jm_getSessionTimeout_0 [this]
  (let []
        (JR/invoke (JR/fget this :basicUserRole) :jm_getSessionTimeout_0)))

    
(defn jm_getSessionInactivityTimeout_0 [this]
  (let []
        (JR/invoke (JR/fget this :basicUserRole) :jm_getSessionInactivityTimeout_0)))



