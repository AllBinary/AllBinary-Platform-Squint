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
;; package views.admin.inventory

(ns AddFileValidationView (:require-macros [JR]))

(JR/register 'AddFileValidationView 'InventoryItemView '[ValidationComponentInterface])

(def jsv_ADDPRODUCT (atom nil))
(def jsv_NEXTSTEP (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_ADDPRODUCT [] (JR/ensure-init jclinit-state jclinit) @jsv_ADDPRODUCT)
(defn jstatic_set_ADDPRODUCT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ADDPRODUCT v))
(defn jstatic_NEXTSTEP [] (JR/ensure-init jclinit-state jclinit) @jsv_NEXTSTEP)
(defn jstatic_set_NEXTSTEP [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_NEXTSTEP v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_ADDPRODUCT "Add Product")
    (reset! jsv_NEXTSTEP (str (JR/s (JR/fget (JR/scall 'CommonLabels :jm_getInstance_0) :NEXT)) (JR/s " Step")))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :basicItemData nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :basicItemData (JR/scall 'BasicItemData :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (InventoryItemView/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'AddFileValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_command (volatile! nil) l_stringBuffer (volatile! nil) l_basicItemValidation (volatile! nil) l_storeFrontInterface (volatile! nil) l_fullCategory (volatile! nil) l_categoryFile (volatile! nil) l_imageFileItemObject (volatile! nil) l_fileItem (volatile! nil) l_fileName (volatile! nil) l_size (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_command (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/sget 'GLOBALS2 "ADMINCOMMAND")))
            (if (or (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_command) (and (not (== (JR/invoke @l_command :jm_compareTo_1 (AddFileValidationView/jstatic_ADDPRODUCT)) 0)) (not (== (JR/invoke @l_command :jm_compareTo_1 (AddFileValidationView/jstatic_NEXTSTEP)) 0))))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "Invalid AdminCommand: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_command)
                    (JR/invoke @l_stringBuffer :jm_append_1 " must be: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (AddFileValidationView/jstatic_ADDPRODUCT))
                    (JR/invoke @l_stringBuffer :jm_append_1 " or ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (AddFileValidationView/jstatic_NEXTSTEP))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (JR/jreturn false)))
            (vreset! l_basicItemValidation (BasicItemValidation/jnew_1 (JR/fget this :itemInterface)))
            (if (JR/eq (JR/invoke @l_basicItemValidation :jm_isValid_0) false)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/invoke @l_basicItemValidation :jm_validationInfo_0) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (JR/jreturn false)))
            (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getStoreName_0)))
            (JR/invoke (JR/fget this :itemInterface) :jm_setCategory_1 (str (JR/s (JR/invoke @l_storeFrontInterface :jm_getCategoryPath_0)) (JR/s (JR/invoke (JR/fget this :itemInterface) :jm_getCategory_0))))
            (vreset! l_fullCategory (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) :jm_append_1 (JR/invoke @l_storeFrontInterface :jm_getCurrentHostNamePath_0)) :jm_append_1 (JR/invoke (JR/fget this :itemInterface) :jm_getCategory_0))))
            (vreset! l_categoryFile (JR/scall 'AbFile :jm_createAbFile_1 @l_fullCategory))
            (if (not (JR/invoke @l_categoryFile :jm_isDirectory_0))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Category Does Not Exist: ") (JR/s @l_fullCategory)) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (JR/jreturn false)))
            (if (some? (JR/invoke (JR/invoke (JR/scall 'InventoryEntityFactory :jm_getInstance_0) :jm_getInventoryEntityInstance_0) :jm_getItem_1 (JR/invoke (JR/fget this :itemInterface) :jm_getId_0)))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Item Already Exists" this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (JR/jreturn false)))
            (vreset! l_imageFileItemObject (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/fget (JR/fget this :basicItemData) :IMAGE)))
            (if (JR/invoke (JR/scall 'HttpFileUploadUtil :jm_getInstance_0) :jm_isValid_1 @l_imageFileItemObject)
                (do
                (vreset! l_fileItem @l_imageFileItemObject)
                (vreset! l_fileName (JR/invoke @l_fileItem :jm_getName_0))
                (vreset! l_size (JR/invoke @l_fileItem :jm_getSize_0))
                (JR/scall 'HttpFileUploadUtil :jm_log_1 @l_fileItem)
                (if (JR/eq (JR/invoke this :jm_isValid_2 @l_fileName @l_size) false)
                    (do
                    (JR/jreturn false)))))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Exception in validation" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'AddFileValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_command (volatile! nil) l_basicItemValidation (volatile! nil) l_storeFrontInterface (volatile! nil) l_fullCategory (volatile! nil) l_categoryFile (volatile! nil) l_e (volatile! nil) l_anyType (volatile! nil) l_fileItem (volatile! nil) l_fileName (volatile! nil) l_fileItemFieldName (volatile! nil) l_size (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (vreset! l_command (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/sget 'GLOBALS2 "ADMINCOMMAND")))
            (if (or (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_command) (and (not (== (JR/invoke @l_command :jm_compareTo_1 (AddFileValidationView/jstatic_ADDPRODUCT)) 0)) (not (== (JR/invoke @l_command :jm_compareTo_1 (AddFileValidationView/jstatic_NEXTSTEP)) 0))))
                (do
                (JR/jreturn (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
            (vreset! l_basicItemValidation (BasicItemValidation/jnew_1 (JR/fget this :itemInterface)))
            (if (JR/eq (JR/invoke @l_basicItemValidation :jm_isValid_0) false)
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_basicItemValidation :jm_validationInfo_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "<br/>")))
            (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getStoreName_0)))
            (vreset! l_fullCategory (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) :jm_append_1 (JR/invoke @l_storeFrontInterface :jm_getCurrentHostNamePath_0)) :jm_append_1 (JR/invoke (JR/fget this :itemInterface) :jm_getCategory_0))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Category: ") (JR/s @l_fullCategory)) this "validationInfo()")))
            (vreset! l_categoryFile (JR/scall 'AbFile :jm_createAbFile_1 @l_fullCategory))
            (if (not (JR/invoke @l_categoryFile :jm_isDirectory_0))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Category ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :itemInterface) :jm_getCategory_0))
                (JR/invoke @l_stringBuffer :jm_append_1 " does not exist.<br />")))
            (try (do
                (if (some? (JR/invoke (JR/invoke (JR/scall 'InventoryEntityFactory :jm_getInstance_0) :jm_getInventoryEntityInstance_0) :jm_getItem_1 (JR/invoke (JR/fget this :itemInterface) :jm_getId_0)))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 "Id is already in use. Refresh the page for a valid id.<br/>"))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je 'MoneyException) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Existing Item With MoneyException" this "validationInfo()")))) :else (throw jt)))))
            (vreset! l_anyType (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/fget (JR/fget this :basicItemData) :IMAGE)))
            (if (JR/invoke (JR/scall 'HttpFileUploadUtil :jm_getInstance_0) :jm_isValid_1 @l_anyType)
                (do
                (vreset! l_fileItem @l_anyType)
                (vreset! l_fileName (JR/invoke @l_fileItem :jm_getName_0))
                (vreset! l_fileItemFieldName (JR/invoke @l_fileItem :jm_getFieldName_0))
                (vreset! l_size (JR/invoke @l_fileItem :jm_getSize_0))
                (JR/invoke this :jm_validationInfo_4 @l_stringBuffer @l_fileName @l_fileItemFieldName @l_size)))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Getting Validation Info")) :else (throw jt))))))))

    
(defn jm_isValid_2 [this p_fileName p_size]
  (let [ l_fileName (volatile! p_fileName) l_size (volatile! p_size) l_fileData (volatile! nil) l_stringBuffer (volatile! nil) l_pathData (volatile! nil) l_extension (volatile! nil) l_uploadMedia (volatile! nil)](JR/method
        (vreset! l_fileData (JR/scall 'FileData :jm_getInstance_0))
        (if (> @l_size (JR/fget @l_fileData :MINIMAGEFILESIZE))
            (do
            (if (< @l_size (JR/fget @l_fileData :MAXIMAGEFILESIZE))
                (do
                (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidRequired_3 @l_fileName (JR/fget @l_fileData :MINLEN) (JR/fget @l_fileData :MAXLEN)))
                    (do
                    (JR/jreturn false))
                    (do
                    (vreset! l_pathData (JR/scall 'AbPathData :jm_getInstance_0))
                    (vreset! l_extension (JR/invoke @l_pathData :jm_getExtension_1 @l_fileName))
                    (vreset! l_uploadMedia (JR/scall 'UploadMediaSingleton :jm_getInstance_0))
                    (if (and (not (JR/invoke @l_uploadMedia :jm_isWriterSupported_1 @l_extension)) (not (JR/invoke @l_uploadMedia :jm_isReaderSupported_1 @l_extension)))
                        (do
                        (JR/jreturn false))))))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "File Size To Large: ")
                    (JR/invoke @l_stringBuffer :jm_appendlong_1 @l_size)
                    (JR/invoke @l_stringBuffer :jm_append_1 ">")
                    (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_fileData :MAXIMAGEFILESIZE))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (JR/jreturn false)))
            (JR/invoke this :jm_processImageFiles_0))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "File Size To Small: ")
                (JR/invoke @l_stringBuffer :jm_appendlong_1 @l_size)
                (JR/invoke @l_stringBuffer :jm_append_1 ">")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_fileData :MINIMAGEFILESIZE))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
            (JR/jreturn false)))
        true)))
(JR/signature 'AddFileValidationView :jm_isValid_2 "Ljava/lang/String;J" 'jm_isValid_2)

    
(defn jm_validationInfo_4 [this p_stringBuffer p_fileName p_fileItemFieldName p_size]
  (let [ l_stringBuffer (volatile! p_stringBuffer) l_fileName (volatile! p_fileName) l_fileItemFieldName (volatile! p_fileItemFieldName) l_size (volatile! p_size) l_fileData (volatile! nil) l_pathData (volatile! nil) l_extension (volatile! nil) l_uploadMedia (volatile! nil)]
        (vreset! l_fileData (JR/scall 'FileData :jm_getInstance_0))
        (if (> @l_size (JR/fget @l_fileData :MINIMAGEFILESIZE))
            (do
            (if (== (JR/invoke @l_fileItemFieldName :jm_compareTo_1 (JR/fget (JR/fget this :basicItemData) :IMAGE)) 0)
                (do
                (if (< @l_size (JR/fget @l_fileData :MAXIMAGEFILESIZE))
                    (do
                    (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidRequired_3 @l_fileName (JR/fget @l_fileData :MINLEN) (JR/fget @l_fileData :MAXLEN)))
                        (do
                        (JR/invoke @l_stringBuffer :jm_append_1 "FileName must be >")
                        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_fileData :MINLEN))
                        (JR/invoke @l_stringBuffer :jm_append_1 " and <")
                        (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_fileData :MAXLEN))
                        (JR/invoke @l_stringBuffer :jm_append_1 "<br/>"))
                        (do
                        (vreset! l_pathData (JR/scall 'AbPathData :jm_getInstance_0))
                        (vreset! l_extension (JR/invoke @l_pathData :jm_getExtension_1 @l_fileName))
                        (vreset! l_uploadMedia (JR/scall 'UploadMediaSingleton :jm_getInstance_0))
                        (if (and (not (JR/invoke @l_uploadMedia :jm_isWriterSupported_1 @l_extension)) (not (JR/invoke @l_uploadMedia :jm_isReaderSupported_1 @l_extension)))
                            (do
                            (JR/invoke @l_stringBuffer :jm_append_1 "Image type: ")
                            (JR/invoke @l_stringBuffer :jm_append_1 @l_extension)
                            (JR/invoke @l_stringBuffer :jm_append_1 " not supported.<br />"))))))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 "Image File Is To Large. ")
                    (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_fileData :MINIMAGEFILESIZE))
                    (JR/invoke @l_stringBuffer :jm_append_1 " < > ")
                    (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_fileData :MAXIMAGEFILESIZE))
                    (JR/invoke @l_stringBuffer :jm_append_1 "<br/>"))))))
            (do
            (JR/invoke @l_stringBuffer :jm_append_1 "Image File Is To Small. ")
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_fileData :MINIMAGEFILESIZE))
            (JR/invoke @l_stringBuffer :jm_append_1 " < > ")
            (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_fileData :MAXIMAGEFILESIZE))
            (JR/invoke @l_stringBuffer :jm_append_1 "<br/>")))))
(JR/signature 'AddFileValidationView :jm_validationInfo_4 "Lorg/allbinary/logic/string/StringMaker;Ljava/lang/String;Ljava/lang/String;J" 'jm_validationInfo_4)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'InventoryItemView this :jm_getTransformInfoInterface_0)))



