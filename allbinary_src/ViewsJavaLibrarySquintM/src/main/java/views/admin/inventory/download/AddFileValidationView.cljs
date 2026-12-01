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
;; package views.admin.inventory.download

(ns AddFileValidationView (:require-macros [JR]))

(JR/register 'AddFileValidationView 'DownloadableInventoryItemView '[ValidationComponentInterface])

(def jsv_ADDPRODUCT (atom nil))
(def jsv_ADDANOTHERDOWNLOADABLE (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_ADDPRODUCT [] (JR/ensure-init jclinit-state jclinit) @jsv_ADDPRODUCT)
(defn jstatic_set_ADDPRODUCT [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ADDPRODUCT v))
(defn jstatic_ADDANOTHERDOWNLOADABLE [] (JR/ensure-init jclinit-state jclinit) @jsv_ADDANOTHERDOWNLOADABLE)
(defn jstatic_set_ADDANOTHERDOWNLOADABLE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ADDANOTHERDOWNLOADABLE v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_ADDPRODUCT "Finish")
    (reset! jsv_ADDANOTHERDOWNLOADABLE "Add Another")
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
        (DownloadableInventoryItemView/jinit_1 this @l_transformInfoInterface) (jinitfields this))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'AddFileValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_isValid_0 [this]
  (let [ l_command (volatile! nil) l_inventoryEntity (volatile! nil) l_e (volatile! nil) l_storeFrontInterface (volatile! nil) l_fullCategory (volatile! nil) l_categoryFile (volatile! nil) l_downloadableFileObject (volatile! nil) l_fileItem (volatile! nil) l_fileName (volatile! nil) l_size (volatile! nil) l_licenseFileObject (volatile! nil) l_extraFilesObject (volatile! nil) l_hashMap (volatile! nil) l_licenseObject (volatile! nil) l_fileObject (volatile! nil) l_downloadableItemValidation (volatile! nil)](JR/method
        (try (do
            (vreset! l_command (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/sget 'GLOBALS2 "ADMINCOMMAND")))
            (if (or (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_command) (and (not (== (JR/invoke @l_command :jm_compareTo_1 (AddFileValidationView/jstatic_ADDPRODUCT)) 0)) (not (== (JR/invoke @l_command :jm_compareTo_1 (AddFileValidationView/jstatic_ADDANOTHERDOWNLOADABLE)) 0))))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Invalid AdminCommand=") (JR/s @l_command)) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (JR/jreturn false)))
            (try (do
                (vreset! l_inventoryEntity (JR/invoke (JR/scall 'InventoryEntityFactory :jm_getInstance_0) :jm_getInventoryEntityInstance_0))
                (JR/fset this :itemInterface (JR/invoke @l_inventoryEntity :jm_getItem_1 (JR/fget this :id))))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je 'MoneyException) (do (vreset! l_e je)
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Existing Item With MoneyException" this (JR/fget (JR/fget this :commonStrings) :IS_VALID) @l_e)))) :else (throw jt)))))
            (if (nil? (JR/fget this :itemInterface))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Item Does Not Exist" this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (JR/jreturn false)))
            (if (JR/eq (JR/invoke (BasicItemValidation/jnew_1 (JR/fget this :itemInterface)) :jm_isValid_0) false)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "BasicItem is not valid" this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (JR/jreturn false)))
            (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getStoreName_0)))
            (vreset! l_fullCategory (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0)) :jm_append_1 (JR/invoke @l_storeFrontInterface :jm_getCurrentHostNamePath_0)) :jm_append_1 (JR/invoke (JR/fget this :itemInterface) :jm_getCategory_0))))
            (vreset! l_categoryFile (JR/scall 'AbFile :jm_createAbFile_1 @l_fullCategory))
            (if (not (JR/invoke @l_categoryFile :jm_isDirectory_0))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "Category Does Not Exist: ") (JR/s @l_fullCategory)) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (JR/jreturn false)))
            (vreset! l_downloadableFileObject (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/sget 'DownloadItemData "FILE")))
            (if (JR/invoke (JR/scall 'HttpFileUploadUtil :jm_getInstance_0) :jm_isValid_1 @l_downloadableFileObject)
                (do
                (vreset! l_fileItem @l_downloadableFileObject)
                (vreset! l_fileName (JR/invoke @l_fileItem :jm_getName_0))
                (vreset! l_size (JR/invoke @l_fileItem :jm_getSize_0))
                (JR/scall 'HttpFileUploadUtil :jm_log_1 @l_fileItem)
                (if (JR/eq (JR/invoke this :jm_isValid_2 @l_fileName @l_size) false)
                    (do
                    (JR/jreturn false))
                    (do
                    (JR/invoke this :jm_processFile_1 @l_fileItem)
                    (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_put_2 (JR/sget 'DownloadItemData "SIZE") (JR/s @l_size)))))
                (do
                (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_remove_1 (JR/sget 'DownloadItemData "FILE"))))
            (vreset! l_licenseFileObject (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/sget 'DownloadItemData "LICENSE_FILE")))
            (if (JR/invoke (JR/scall 'HttpFileUploadUtil :jm_getInstance_0) :jm_isValid_1 @l_licenseFileObject)
                (do
                (vreset! l_fileItem @l_licenseFileObject)
                (vreset! l_fileName (JR/invoke @l_fileItem :jm_getName_0))
                (vreset! l_size (JR/invoke @l_fileItem :jm_getSize_0))
                (JR/scall 'HttpFileUploadUtil :jm_log_1 @l_fileItem)
                (if (JR/eq (JR/invoke this :jm_isValid_2 @l_fileName @l_size) false)
                    (do
                    nil)
                    (do
                    (JR/invoke this :jm_processFile_1 @l_fileItem))))
                (do
                (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_remove_1 (JR/sget 'DownloadItemData "LICENSE_FILE"))))
            (vreset! l_extraFilesObject (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/sget 'DownloadItemData "EXTRA_FILES")))
            (if (JR/invoke (JR/scall 'HttpFileUploadUtil :jm_getInstance_0) :jm_isValid_1 @l_extraFilesObject)
                (do
                (vreset! l_fileItem @l_extraFilesObject)
                (vreset! l_fileName (JR/invoke @l_fileItem :jm_getName_0))
                (vreset! l_size (JR/invoke @l_fileItem :jm_getSize_0))
                (JR/scall 'HttpFileUploadUtil :jm_log_1 @l_fileItem)
                (if (JR/eq (JR/invoke this :jm_isValid_2 @l_fileName @l_size) false)
                    (do
                    nil)
                    (do
                    (JR/invoke this :jm_processFile_1 @l_fileItem)
                    (JR/invoke this :jm_unzip_1 @l_fileItem))))
                (do
                (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_remove_1 (JR/sget 'DownloadItemData "EXTRA_FILES"))))
            (vreset! l_hashMap (JR/invoke this :jm_getRequestHashMap_0))
            (JR/invoke @l_hashMap :jm_put_2 (JR/fget (JR/fget this :basicItemData) :ID) (JR/invoke (JR/fget this :itemInterface) :jm_getId_0))
            (vreset! l_licenseObject (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "LICENSE_FILE")))
            (if (some? @l_licenseObject)
                (do
                (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'DownloadItemData "LICENSE_FILE") (JR/invoke @l_licenseObject :jm_getName_0)))
                (do
                (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'DownloadItemData "LICENSE_FILE") (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
            (vreset! l_fileObject (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "FILE")))
            (if (some? @l_fileObject)
                (do
                (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'DownloadItemData "FILE") (JR/invoke @l_fileObject :jm_getName_0)))
                (do
                (JR/invoke @l_hashMap :jm_put_2 (JR/sget 'DownloadItemData "FILE") (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
            (JR/fset this :downloadableItem (DownloadableItem/jnew_1 @l_hashMap))
            (vreset! l_downloadableItemValidation (DownloadableItemValidation/jnew_1 (JR/fget this :downloadableItem)))
            (if (JR/eq (JR/invoke @l_downloadableItemValidation :jm_isValid_0) false)
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "DownloadableItem is not valid" this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (JR/jreturn false)))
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
  (let [ l_stringBuffer (volatile! nil) l_command (volatile! nil) l_ITEM_NOT_FOUND (volatile! nil) l_basicItemValidation (volatile! nil) l_storeFrontInterface (volatile! nil) l_fullCategory (volatile! nil) l_categoryFile (volatile! nil) l_downloadableFileObject (volatile! nil) l_fileItem (volatile! nil) l_fileName (volatile! nil) l_size (volatile! nil) l_licenseFileObject (volatile! nil) l_extraFilesObject (volatile! nil) l_downloadableItemValidation (volatile! nil) l_log (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (vreset! l_command (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/sget 'GLOBALS2 "ADMINCOMMAND")))
            (if (or (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isEmpty_1 @l_command) (and (not (== (JR/invoke @l_command :jm_compareTo_1 (AddFileValidationView/jstatic_ADDPRODUCT)) 0)) (not (== (JR/invoke @l_command :jm_compareTo_1 (AddFileValidationView/jstatic_ADDANOTHERDOWNLOADABLE)) 0))))
                (do
                (JR/jreturn (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))))
            (if (nil? (JR/fget this :itemInterface))
                (do
                (vreset! l_ITEM_NOT_FOUND "Item Does Not Exist")
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_ITEM_NOT_FOUND this "validationInfo()")))
                (JR/jreturn @l_ITEM_NOT_FOUND)))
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
                (JR/invoke @l_stringBuffer :jm_append_1 " does not exist.")
                (JR/invoke @l_stringBuffer :jm_append_1 "<br />")))
            (vreset! l_downloadableFileObject (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/sget 'DownloadItemData "FILE")))
            (if (JR/invoke (JR/scall 'HttpFileUploadUtil :jm_getInstance_0) :jm_isValid_1 @l_downloadableFileObject)
                (do
                (vreset! l_fileItem @l_downloadableFileObject)
                (vreset! l_fileName (JR/invoke @l_fileItem :jm_getName_0))
                (vreset! l_size (JR/invoke @l_fileItem :jm_getSize_0))
                (JR/invoke this :jm_validationInfo_3 @l_stringBuffer @l_fileName @l_size))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Download File Missing")
                (JR/invoke @l_stringBuffer :jm_append_1 "<br/>")))
            (vreset! l_licenseFileObject (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/sget 'DownloadItemData "LICENSE_FILE")))
            (if (JR/invoke (JR/scall 'HttpFileUploadUtil :jm_getInstance_0) :jm_isValid_1 @l_licenseFileObject)
                (do
                (vreset! l_fileItem @l_licenseFileObject)
                (vreset! l_fileName (JR/invoke @l_fileItem :jm_getName_0))
                (vreset! l_size (JR/invoke @l_fileItem :jm_getSize_0))
                (JR/invoke this :jm_validationInfo_3 @l_stringBuffer @l_fileName @l_size))
                (do
                nil))
            (vreset! l_extraFilesObject (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/sget 'DownloadItemData "EXTRA_FILES")))
            (if (JR/invoke (JR/scall 'HttpFileUploadUtil :jm_getInstance_0) :jm_isValid_1 @l_extraFilesObject)
                (do
                (vreset! l_fileItem @l_extraFilesObject)
                (vreset! l_fileName (JR/invoke @l_fileItem :jm_getName_0))
                (vreset! l_size (JR/invoke @l_fileItem :jm_getSize_0))
                (JR/invoke this :jm_validationInfo_3 @l_stringBuffer @l_fileName @l_size))
                (do
                nil))
            (if (some? (JR/fget this :downloadableItem))
                (do
                (vreset! l_downloadableItemValidation (DownloadableItemValidation/jnew_1 (JR/fget this :downloadableItem)))
                (if (JR/eq (JR/invoke @l_downloadableItemValidation :jm_isValid_0) false)
                    (do
                    (vreset! l_log (JR/invoke @l_downloadableItemValidation :jm_validationInfo_0))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_log this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_log)
                    (JR/invoke @l_stringBuffer :jm_append_1 "<br/>")))))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 "Failed to generate validation error info" this "validationInfo()" @l_e)))
            (JR/jreturn "Error Getting Validation Info")) :else (throw jt))))))))

    
(defn jm_isValid_2 [this p_fileName p_size]
  (let [ l_fileName (volatile! p_fileName) l_size (volatile! p_size) l_fileData (volatile! nil) l_stringBuffer (volatile! nil)](JR/method
        (vreset! l_fileData (JR/scall 'FileData :jm_getInstance_0))
        (if (> @l_size (JR/fget @l_fileData :MINDOWNLOADABLEFILESIZE))
            (do
            (if (< @l_size (JR/fget @l_fileData :MAXDOWNLOADABLEFILESIZE))
                (do
                (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidRequired_3 @l_fileName (JR/fget @l_fileData :MINLEN) (JR/fget @l_fileData :MAXLEN)))
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                        (do
                        (vreset! l_stringBuffer (StringMaker/jnew_0))
                        (JR/invoke @l_stringBuffer :jm_append_1 "File name is not valid: ")
                        (JR/invoke @l_stringBuffer :jm_append_1 @l_fileName)
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                    (JR/jreturn false))
                    (do
                    nil)))
                (do
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "File Size To Large: ")
                    (JR/invoke @l_stringBuffer :jm_appendlong_1 @l_size)
                    (JR/invoke @l_stringBuffer :jm_append_1 ">")
                    (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_fileData :MAXDOWNLOADABLEFILESIZE))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
                (JR/jreturn false))))
            (do
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEW))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "File Size To Small: ")
                (JR/invoke @l_stringBuffer :jm_appendlong_1 @l_size)
                (JR/invoke @l_stringBuffer :jm_append_1 ">")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_fileData :MINDOWNLOADABLEFILESIZE))
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this (JR/fget (JR/fget this :commonStrings) :IS_VALID))))
            (JR/jreturn false)))
        true)))
(JR/signature 'AddFileValidationView :jm_isValid_2 "Ljava/lang/String;J" 'jm_isValid_2)

    
(defn jm_validationInfo_3 [this p_stringBuffer p_fileName p_size]
  (let [ l_stringBuffer (volatile! p_stringBuffer) l_fileName (volatile! p_fileName) l_size (volatile! p_size) l_fileData (volatile! nil)]
        (vreset! l_fileData (JR/scall 'FileData :jm_getInstance_0))
        (if (> @l_size (JR/fget @l_fileData :MINDOWNLOADABLEFILESIZE))
            (do
            (if (< @l_size (JR/fget @l_fileData :MAXDOWNLOADABLEFILESIZE))
                (do
                (if (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isValidRequired_3 @l_fileName (JR/fget @l_fileData :MINLEN) (JR/fget @l_fileData :MAXLEN)))
                    (do
                    (JR/invoke @l_stringBuffer :jm_append_1 "File Name must be more than ")
                    (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_fileData :MINLEN))
                    (JR/invoke @l_stringBuffer :jm_append_1 " and less than ")
                    (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_fileData :MAXLEN))
                    (JR/invoke @l_stringBuffer :jm_append_1 " characters in length: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 @l_fileName)
                    (JR/invoke @l_stringBuffer :jm_append_1 "<br/>"))
                    (do
                    nil)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "File Is Not The Right Size. ")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_fileData :MINDOWNLOADABLEFILESIZE))
                (JR/invoke @l_stringBuffer :jm_append_1 "< >")
                (JR/invoke @l_stringBuffer :jm_appendint_1 (JR/fget @l_fileData :MAXDOWNLOADABLEFILESIZE))
                (JR/invoke @l_stringBuffer :jm_append_1 "<br/>")))))))
(JR/signature 'AddFileValidationView :jm_validationInfo_3 "Lorg/allbinary/logic/string/StringMaker;Ljava/lang/String;J" 'jm_validationInfo_3)

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'DownloadableInventoryItemView this :jm_getTransformInfoInterface_0)))



