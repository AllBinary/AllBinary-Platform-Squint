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
;; package views.admin.storefront

(ns AddValidationStoreFrontView (:require-macros [JR]))

(JR/register 'AddValidationStoreFrontView 'HttpContextView '[ValidationComponentInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :newStoreFrontInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface p_transformInfoInterface]
        (HttpContextView/jinit_1 this l_transformInfoInterface) (jinitfields this)
        (JR/fset this :newStoreFrontInterface (StoreFront/jnew_1 (JR/invoke (JR/invoke this :jm_getPageContext_0) :jm_getRequest_0)))
        (if (nil? (JR/invoke (JR/fget this :newStoreFrontInterface) :jm_getName_0))
            (do
            (JR/invoke (JR/fget this :newStoreFrontInterface) :jm_setName_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getStoreName_0)))))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'AddValidationStoreFrontView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_valid (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_valid true)
            (if (JR/eq (JR/invoke (JR/fget this :newStoreFrontInterface) :jm_isValid_0) false)
                (do
                (vreset! l_valid false)))
            (if (some? (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke (JR/fget this :newStoreFrontInterface) :jm_getName_0)))
                (do
                (vreset! l_valid false)))
            (if (JR/invoke (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 (AbPath/jnew_2 (AddValidationStoreFrontView/jm_getStoreViewsPath_0 this) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))) :jm_isFile_0)
                (do
                (vreset! l_valid false)))
            (JR/jreturn @l_valid))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate form" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_getStoreViewsPath_0 [this]
  (let [ l_stringBuffer (volatile! nil)]
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getMainPath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget (JR/scall 'FREEBLISKET_PATH_GLOBALS :jm_getInstance_0) :XSLPATH))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :newStoreFrontInterface) :jm_getName_0))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (if (JR/eq (JR/invoke (JR/fget this :newStoreFrontInterface) :jm_isValid_0) false)
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :newStoreFrontInterface) :jm_validationInfo_0))))
            (if (some? (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke (JR/fget this :newStoreFrontInterface) :jm_getName_0)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Store name already used<br/>")))
            (if (JR/invoke (JR/scall 'AbFile :jm_createAbFileFromAbPath_1 (AbPath/jnew_2 (AddValidationStoreFrontView/jm_getStoreViewsPath_0 this) (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))) :jm_isFile_0)
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Store name clashes with template name<br/>")))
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
  (let [ l_document p_document]
        nil))
(JR/signature 'AddValidationStoreFrontView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_view_0 [this]
  (let []
        (JR/invoke (JR/scall 'ValidationOnlyTempUtil :jm_getInstance_0) :jm_view_1 this)))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'HttpContextView this :jm_getTransformInfoInterface_0)))



