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

(ns EditValidationUserView (:require-macros [JR]))

(JR/register 'EditValidationUserView 'UserView '[ValidationComponentInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :userName nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_httpServletRequest (volatile! nil) l_hashMap (volatile! nil)]
        (UserView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (vreset! l_httpServletRequest (JR/invoke (JR/invoke this :jm_getPageContext_0) :jm_getRequest_0))
        (vreset! l_hashMap (JR/invoke (RequestParams/jnew_1 @l_httpServletRequest) :jm_toHashMap_0))
        (JR/fset this :userName (JR/invoke (UserName/jnew_1 @l_hashMap) :jm_get_0)))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'EditValidationUserView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (if (JR/eq (JR/invoke (JR/scall 'UserName :jm_getInstance_0) :jm_isValid_1 (JR/fget this :userName)) true)
                (do
                (JR/fset this :user (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_getUser_1 (JR/fget this :userName)))
                (if (nil? (JR/fget this :user))
                    (do
                    (JR/jreturn false))))
                (do
                (JR/jreturn false)))
            (JR/jreturn (JR/invoke (JR/fget this :user) :jm_isValid_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate form" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (if (JR/eq (JR/invoke (JR/scall 'UserName :jm_getInstance_0) :jm_isValid_1 (JR/fget this :userName)) true)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "User Name is valid" this "validationInfo()")))
                (JR/fset this :user (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_getUser_1 (JR/fget this :userName)))
                (if (nil? (JR/fget this :user))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 "User does not exist.<br />")
                    (JR/jreturn (JR/to-string-of @l_stringBuffer)))))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "User Name is not valid.<br />")
                (JR/jreturn (JR/to-string-of @l_stringBuffer))))
            (if (JR/eq (JR/invoke (JR/fget this :user) :jm_isValid_0) false)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "User exists but is invalid - Probably manually modified" this "validationInfo()")))
                (JR/invoke @l_stringBuffer :jm_append_1 "User data is not valid - Please call administrator.<br />")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :user) :jm_validationInfo_0))))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Validating Form")) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'EditValidationUserView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'UserView this :jm_getTransformInfoInterface_0)))



