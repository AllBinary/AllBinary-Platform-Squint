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

(ns WorkflowEditorWebStoreAdminUser (:require-macros [JR]))

(JR/register 'WorkflowEditorWebStoreAdminUser 'User '[])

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
        (User/jinit_0 this) (jinitfields this))
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'WorkflowEditorWebStoreAdminUser)] (jinit_0 o) o))

    
(defn jinit_1 [this p_userHashMap]
  (let [ l_userHashMap (volatile! p_userHashMap)]
        (User/jinit_1 this @l_userHashMap) (jinitfields this))
  this)

(defn jnew_1 [p_userHashMap ]
  (let [o (JR/alloc 'WorkflowEditorWebStoreAdminUser)] (jinit_1 o p_userHashMap) o))

    
(defn jm_validateSession_1 [this p_weblisketSession]
  (let [ l_weblisketSession (volatile! p_weblisketSession)]
        (JR/invoke-super 'User this :jm_validateSession_1 @l_weblisketSession)
        (JR/invoke this :jm_updateSession_1 @l_weblisketSession)))
(JR/signature 'WorkflowEditorWebStoreAdminUser :jm_validateSession_1 "Lorg/allbinary/logic/communication/http/request/session/WeblisketSessionInterface;" 'jm_validateSession_1)

    
(defn jm_updateSession_1 [this p_weblisketSession]
  (let [ l_weblisketSession (volatile! p_weblisketSession)]
        (JR/invoke @l_weblisketSession :jm_setStoreName_1 (JR/invoke this :jm_getPermissions_0))))
(JR/signature 'WorkflowEditorWebStoreAdminUser :jm_updateSession_1 "Lorg/allbinary/logic/communication/http/request/session/WeblisketSessionInterface;" 'jm_updateSession_1)



