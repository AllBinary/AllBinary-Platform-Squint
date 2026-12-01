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
;; package org.allbinary.business.user.modules.admin.store.web.workflow.editor

(ns WorkflowEditorWebStoreAdminUserFactory (:require-macros [JR]))

(JR/register 'WorkflowEditorWebStoreAdminUserFactory nil '[UserFactoryInterface])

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
  (let [o (JR/alloc 'WorkflowEditorWebStoreAdminUserFactory)] (jinit_0 o) o))

    
(defn jm_getInstance_0 [this]
  (let []
        (WorkflowEditorWebStoreAdminUser/jnew_0)))

    
(defn jm_getInstance_1 [this p_hashMap]
  (let [ l_hashMap (volatile! p_hashMap)]
        (WorkflowEditorWebStoreAdminUser/jnew_1 @l_hashMap)))
(JR/signature 'WorkflowEditorWebStoreAdminUserFactory :jm_getInstance_1 "Ljava/util/HashMap;" 'jm_getInstance_1)



