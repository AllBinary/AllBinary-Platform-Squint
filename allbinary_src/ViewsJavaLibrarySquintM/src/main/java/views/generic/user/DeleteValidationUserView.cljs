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
;; package views.generic.user

(ns DeleteValidationUserView (:require-macros [JR]))

(JR/register 'DeleteValidationUserView 'UserView '[ValidationComponentInterface])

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
        (JR/fset this :userName (JR/invoke (UserName/jnew_1 @l_hashMap) :jm_get_0))
        (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
            (do
            (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "User Name: ") (JR/s (JR/fget this :userName))) this (JR/fget (JR/fget this :commonStrings) :CONSTRUCTOR)))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'DeleteValidationUserView)] (jinit_1 o p_transformInfoInterface) o))

    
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
            (JR/jreturn true))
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
                (JR/fset this :user (JR/invoke (JR/scall 'UserEntityFactory :jm_getInstance_0) :jm_getUser_1 (JR/fget this :userName)))
                (if (nil? (JR/fget this :user))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 "User does not exist.<br />"))))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "User Name is not valid.<br />")))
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
(JR/signature 'DeleteValidationUserView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'UserView this :jm_getTransformInfoInterface_0)))



