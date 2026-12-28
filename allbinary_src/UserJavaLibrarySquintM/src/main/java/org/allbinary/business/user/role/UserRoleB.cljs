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

(ns UserRoleB (:require-macros [JR]))

(JR/register 'UserRoleB 'UserRole '[])

(def jsv_CLASS_LOCK_OBJECT (atom nil))
(def jsv_roleVector (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_CLASS_LOCK_OBJECT [] (JR/ensure-init jclinit-state jclinit) @jsv_CLASS_LOCK_OBJECT)
(defn jstatic_set_CLASS_LOCK_OBJECT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_CLASS_LOCK_OBJECT v))
(defn jstatic_roleVector [] (JR/ensure-init jclinit-state jclinit) @jsv_roleVector)
(defn jstatic_set_roleVector [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_roleVector v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_CLASS_LOCK_OBJECT (SynchObject/jnew_0))
    (reset! jsv_roleVector (BasicArrayListD/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_2 [this p_aBasicUserRole p_aUserFactoryInterface]
  (let [ l_aBasicUserRole p_aBasicUserRole l_aUserFactoryInterface p_aUserFactoryInterface]
        (UserRole/jinit_2 this l_aBasicUserRole l_aUserFactoryInterface) (jinitfields this)
        (JR/invoke (UserRoleB/jstatic_roleVector) :jm_add_1 this))
  this)

(defn jnew_2 [p_aBasicUserRole p_aUserFactoryInterface ]
  (let [o (JR/alloc 'UserRoleB)] (jinit_2 o p_aBasicUserRole p_aUserFactoryInterface) o))

    
(defn jm_getRole_1 [p_role]
  (let [this nil l_role p_role l_roleVector (volatile! nil) l_size (volatile! nil) l_userRole (volatile! nil) l_index (volatile! nil)](JR/method
        (JR/locking (UserRoleB/jstatic_CLASS_LOCK_OBJECT)
            (JR/scall 'UserRoleFactory :jm_getInstance_0)
            (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 l_role))
                (do
                (vreset! l_roleVector (UserRoleB/jm_getAll_0))
                (vreset! l_size (JR/invoke @l_roleVector :jm_size_0))
                (do (vreset! l_index 0)
                    (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
                    (vreset! l_userRole (JR/invoke @l_roleVector :jm_get_1 @l_index))
                    (if (== (JR/invoke l_role :jm_compareTo_1 (JR/to-string-of @l_userRole)) 0)
                        (do
                        (JR/jreturn @l_userRole)))))))
            (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Unable to get role - Unknown Role = ") (JR/s l_role))))))))

    
(defn jm_getAll_0 []
  (let [this nil]
        (JR/scall 'UserRoleFactory :jm_getInstance_0)
        (UserRoleB/jstatic_roleVector)))



