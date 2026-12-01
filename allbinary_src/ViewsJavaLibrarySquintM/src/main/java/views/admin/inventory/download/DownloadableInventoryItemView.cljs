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

(ns DownloadableInventoryItemView (:require-macros [JR]))

(JR/register 'DownloadableInventoryItemView 'HttpStoreComponentView '[RequestMapInterface])

(def jsv_TYPE_ID (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_TYPE_ID [] (JR/ensure-init jclinit-state jclinit) @jsv_TYPE_ID)
(defn jstatic_set_TYPE_ID [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TYPE_ID v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_TYPE_ID 11)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :basicItemData nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :id nil)
  (JR/fdefault this :itemInterface nil)
  (JR/fdefault this :downloadableItem nil)
  (JR/fdefault this :requestHashMap nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :basicItemData (JR/scall 'BasicItemData :jm_getInstance_0))
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/fset this :request (JR/invoke (JR/invoke this :jm_getPageContext_0) :jm_getRequest_0))
        (JR/invoke this :jm_getFormData_0))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'DownloadableInventoryItemView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jinit_2 [this p_transformInfoInterface p_empty]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_empty (volatile! p_empty)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/fset this :request (JR/invoke (JR/invoke this :jm_getPageContext_0) :jm_getRequest_0)))
  this)

(defn jnew_2 [p_transformInfoInterface p_empty ]
  (let [o (JR/alloc 'DownloadableInventoryItemView)] (jinit_2 o p_transformInfoInterface p_empty) o))

    
(defn jm_getTypeId_0 [this]
  (let []
        (DownloadableInventoryItemView/jstatic_TYPE_ID)))

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/invoke this :jm_setRequestHashMap_1 (JR/invoke (MultipartRequestParams/jnew_1 (JR/fget this :request)) :jm_toHashMap_0))
        (JR/fset this :id (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/fget (JR/fget this :basicItemData) :ID)))))

    
(defn jm_addDomNodeInterfaces_0 [this]
  (let [ l_vector (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (if (some? (JR/fget this :downloadableItem))
            (do
            (JR/invoke @l_vector :jm_add_1 (DownloadableItemView/jnew_1 (JR/fget this :downloadableItem)))))
        (JR/invoke this :jm_addDomNodeInterface_1 (BasicItemView/jnew_2 (JR/fget this :itemInterface) @l_vector))))

    
(defn jm_view_0 [this]
  (let [ l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke this :jm_addDomNodeInterfaces_0)
            (JR/jreturn (JR/invoke-super 'HttpStoreComponentView this :jm_view_0)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "view()" @l_e)))
            (JR/jthrow @l_e)) :else (throw jt))))))))

    
(defn jm_processFile_1 [this p_fileItem]
  (let [ l_fileItem (volatile! p_fileItem) l_fileName (volatile! nil) l_fullPath (volatile! nil) l_itemResourceFile (volatile! nil) l_stringBuffer (volatile! nil) l_file (volatile! nil) l_byteArray (volatile! nil)]
        (vreset! l_fileName (JR/invoke @l_fileItem :jm_getName_0))
        (vreset! l_fullPath (JR/invoke this :jm_getItemFilePath_0))
        (vreset! l_itemResourceFile (JR/scall 'AbFile :jm_createAbFile_1 @l_fullPath))
        (JR/invoke @l_itemResourceFile :jm_mkdir_0)
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_fullPath)
        (JR/invoke @l_stringBuffer :jm_append_1 @l_fileName)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "FileName: ") (JR/s @l_fileName)) this "processFile()")
        (vreset! l_file (JR/scall 'AbFile :jm_createAbFile_1 (JR/to-string-of @l_stringBuffer)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/invoke @l_file :jm_getPath_0) this "processFiles()")
        (JR/invoke @l_file :jm_createNewFile_0)
        (vreset! l_byteArray (JR/invoke @l_fileItem :jm_get_0))
        (JR/invoke (JR/scall 'FileUtil :jm_getInstance_0) :jm_write_2 (JR/jvm-new java.io.ByteArrayInputStream @l_byteArray) @l_file)))
(JR/signature 'DownloadableInventoryItemView :jm_processFile_1 "Lorg/apache/commons/fileupload/FileItem;" 'jm_processFile_1)

    
(defn jm_unzip_1 [this p_fileItem]
  (let [ l_fileItem (volatile! p_fileItem) l_fileName (volatile! nil) l_fullPath (volatile! nil) l_stringBuffer (volatile! nil) l_file (volatile! nil)]
        (vreset! l_fileName (JR/invoke @l_fileItem :jm_getName_0))
        (vreset! l_fullPath (JR/invoke this :jm_getItemFilePath_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 @l_fullPath)
        (JR/invoke @l_stringBuffer :jm_append_1 @l_fileName)
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s "FileName: ") (JR/s @l_fileName)) this "unzip()")
        (vreset! l_file (JR/scall 'AbFile :jm_createAbFile_1 (JR/to-string-of @l_stringBuffer)))
        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/invoke @l_file :jm_getPath_0) this "unzip()")
        (JR/invoke (JR/scall 'ZipFileUtil :jm_getInstance_0) :jm_unzip_3 @l_fullPath @l_file @l_fileName)))
(JR/signature 'DownloadableInventoryItemView :jm_unzip_1 "Lorg/apache/commons/fileupload/FileItem;" 'jm_unzip_1)

    
(defn jm_getItemFilePath_0 [this]
  (let [ l_storeFrontInterface (volatile! nil) l_filePathData (volatile! nil) l_stringBuffer (volatile! nil)]
        (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getStoreName_0)))
        (vreset! l_filePathData (JR/scall 'FilePathData :jm_getInstance_0))
        (vreset! l_stringBuffer (StringMaker/jnew_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/scall 'URLGLOBALS :jm_getWebappPath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke @l_storeFrontInterface :jm_getCurrentHostNamePath_0))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :itemInterface) :jm_getCategory_0))
        (JR/invoke @l_stringBuffer :jm_appendchar_1 (JR/fget @l_filePathData :SEPARATORCHAR))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :itemInterface) :jm_getId_0))
        (JR/invoke @l_stringBuffer :jm_appendchar_1 (JR/fget @l_filePathData :SEPARATORCHAR))
        (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0))
        (JR/invoke @l_stringBuffer :jm_appendchar_1 (JR/fget @l_filePathData :SEPARATORCHAR))
        (JR/to-string-of @l_stringBuffer)))

    
(defn jm_setRequestHashMap_1 [this p_requestHashMap]
  (let [ l_requestHashMap (volatile! p_requestHashMap)]
        (JR/fset this :requestHashMap @l_requestHashMap)))
(JR/signature 'DownloadableInventoryItemView :jm_setRequestHashMap_1 "Ljava/util/HashMap;" 'jm_setRequestHashMap_1)

    
(defn jm_getRequestHashMap_0 [this]
  (let []
        (JR/fget this :requestHashMap)))

    
(defn jm_getDownloadableItem_0 [this]
  (let []
        (JR/fget this :downloadableItem)))



