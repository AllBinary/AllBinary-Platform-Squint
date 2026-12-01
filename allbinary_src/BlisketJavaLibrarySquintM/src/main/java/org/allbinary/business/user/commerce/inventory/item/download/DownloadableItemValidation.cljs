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
;; package org.allbinary.business.user.commerce.inventory.item.download

(ns DownloadableItemValidation (:require-macros [JR]))

(JR/register 'DownloadableItemValidation 'Validation '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :downloadableItem nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_downloadableItem]
  (let [ l_downloadableItem (volatile! p_downloadableItem)]
    (Validation/jinit_0 this) (jinitfields this)
        (JR/fset this :downloadableItem @l_downloadableItem))
  this)

(defn jnew_1 [p_downloadableItem ]
  (let [o (JR/alloc 'DownloadableItemValidation)] (jinit_1 o p_downloadableItem) o))

    
(defn jm_isValid_0 [this]
  (let [ l_size (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (or (or (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0)) (< (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/jreturn false)))
            (if (and (some? (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0)) (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isNumber_1 (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0))))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getSystem_0)) (< (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getSystem_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getSystem_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getPlatform_0)) (< (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getPlatform_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getPlatform_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getSpecialName_0)) (< (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getSpecialName_0) :jm_length_0) 0)) (> (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getSpecialName_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getVersion_0)) (< (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getVersion_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getVersion_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/jreturn false)))
            (if (or (or (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getChanges_0)) (< (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getChanges_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getChanges_0) :jm_length_0) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (JR/jreturn false)))
            (if (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getSize_0))
                (do
                (JR/jreturn false))
                (do
                (vreset! l_size (JR/to-string-of (JR/invoke (JR/fget this :downloadableItem) :jm_getSize_0)))
                (if (or (< (JR/slength @l_size) 1) (> (JR/slength @l_size) (JR/sget 'AbSqlData "MAXNUM")))
                    (do
                    (JR/jreturn false)))))
            (if (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getValidTime_0))
                (do
                (JR/jreturn false))
                (do
                (vreset! l_size (JR/to-string-of (JR/invoke (JR/fget this :downloadableItem) :jm_getValidTime_0)))
                (if (or (< (JR/slength @l_size) 1) (> (JR/slength @l_size) (JR/sget 'AbSqlData "MAXNUM")))
                    (do
                    (JR/jreturn false)))))
            (if (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getRetries_0))
                (do
                (JR/jreturn false))
                (do
                (vreset! l_size (JR/to-string-of (JR/invoke (JR/fget this :downloadableItem) :jm_getRetries_0)))
                (if (or (< (JR/slength @l_size) 1) (> (JR/slength @l_size) (JR/sget 'AbSqlData "MAXNUM")))
                    (do
                    (JR/jreturn false)))))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to validate form" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_size (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (if (or (or (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0)) (< (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0) :jm_length_0) (JR/sget 'AbSqlData "MAXNUM")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Id is invalid. Must be number < ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/sget 'AbSqlData "MAXNUM"))
                (JR/invoke @l_stringBuffer :jm_append_1 " and > 0 digits.<br/>")))
            (if (and (some? (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0)) (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isNumber_1 (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0))))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Id is invalid. Must be > 0.<br/>")))
            (if (or (or (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getSystem_0)) (< (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getSystem_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getSystem_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "System value is invalid. Must be < ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/sget 'AbSqlData "MAXSTRING"))
                (JR/invoke @l_stringBuffer :jm_append_1 " and > 0 characters long.<br/>")))
            (if (or (or (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getPlatform_0)) (< (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getPlatform_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getPlatform_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Platform value is invalid. Must be < ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/sget 'AbSqlData "MAXSTRING"))
                (JR/invoke @l_stringBuffer :jm_append_1 " and > 0 characters long.<br/>")))
            (if (or (or (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getSpecialName_0)) (< (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getSpecialName_0) :jm_length_0) 0)) (> (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getSpecialName_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Special Name value is invalid. Must be < ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/sget 'AbSqlData "MAXSTRING"))
                (JR/invoke @l_stringBuffer :jm_append_1 " and > 0 characters long.<br/>")))
            (if (or (or (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getVersion_0)) (< (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getVersion_0) :jm_length_0) 1)) (> (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getVersion_0) :jm_length_0) (JR/sget 'AbSqlData "MAXSTRING")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Version value is invalid. Must be < ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/sget 'AbSqlData "MAXSTRING"))
                (JR/invoke @l_stringBuffer :jm_append_1 " and > 0 characters long.<br/>")))
            (if (or (or (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getChanges_0)) (< (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getChanges_0) :jm_length_0) 0)) (> (JR/invoke (JR/invoke (JR/fget this :downloadableItem) :jm_getChanges_0) :jm_length_0) (JR/sget 'AbSqlData "MAXBLOB")))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Changes value is invalid. Must be < ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/sget 'AbSqlData "MAXBLOB"))
                (JR/invoke @l_stringBuffer :jm_append_1 " and >= 0 characters long.<br/>")))
            (if (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getSize_0))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "File Size is null"))
                (do
                (vreset! l_size (JR/to-string-of (JR/invoke (JR/fget this :downloadableItem) :jm_getSize_0)))
                (if (or (< (JR/slength @l_size) 1) (> (JR/slength @l_size) (JR/sget 'AbSqlData "MAXNUM")))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 "File Size is invalid. Must be number < ")
                    (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/sget 'AbSqlData "MAXNUM"))
                    (JR/invoke @l_stringBuffer :jm_append_1 " and > 0 digits.<br/>")))))
            (if (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getValidTime_0))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Valid Time is null"))
                (do
                (vreset! l_size (JR/to-string-of (JR/invoke (JR/fget this :downloadableItem) :jm_getValidTime_0)))
                (if (or (< (JR/slength @l_size) 1) (> (JR/slength @l_size) (JR/sget 'AbSqlData "MAXNUM")))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 "Valid Time is invalid. Must be number < ")
                    (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/sget 'AbSqlData "MAXNUM"))
                    (JR/invoke @l_stringBuffer :jm_append_1 " and > 0 digits.<br/>")))))
            (if (nil? (JR/invoke (JR/fget this :downloadableItem) :jm_getRetries_0))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Retries is null"))
                (do
                (vreset! l_size (JR/to-string-of (JR/invoke (JR/fget this :downloadableItem) :jm_getRetries_0)))
                (if (or (< (JR/slength @l_size) 1) (> (JR/slength @l_size) (JR/sget 'AbSqlData "MAXNUM")))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 "Retries is invalid. Must be number < ")
                    (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/sget 'AbSqlData "MAXNUM"))
                    (JR/invoke @l_stringBuffer :jm_append_1 " and > 0 digits.<br/>")))))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Validating Form")) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'DownloadableItemValidation :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)



