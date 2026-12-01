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
;; package views.admin.user

(ns UsersValidationView (:require-macros [JR]))

(JR/register 'UsersValidationView 'UsersView '[ValidationComponentInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_httpTransformInfoInterface (volatile! nil) l_role (volatile! nil) l_userRole (volatile! nil)]
        (UsersView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (vreset! l_httpTransformInfoInterface (JR/invoke this :jm_getTransformInfoInterface_0))
        (vreset! l_role (JR/invoke (JR/invoke @l_httpTransformInfoInterface :jm_getPropertiesHashMap_0) :jm_get_1 (JR/to-string-of (JR/sget 'UserRoleData "NAME"))))
        (vreset! l_userRole (JR/scall 'UserRoleB :jm_getRole_1 @l_role))
        (JR/fset this :userVector (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_getUsersWithRole_1 @l_userRole)))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'UsersValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (if (> (JR/invoke (JR/fget this :userVector) :jm_size_0) 0)
                (do
                (JR/jreturn true))
                (do
                (JR/jreturn false))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/jreturn "No Users"))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Getting Validation Info")) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'UsersValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'UsersView this :jm_getTransformInfoInterface_0)))



