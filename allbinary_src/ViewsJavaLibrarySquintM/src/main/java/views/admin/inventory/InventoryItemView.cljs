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

(ns InventoryItemView (:require-macros [JR]))

(JR/register 'InventoryItemView 'HttpStoreComponentView '[RequestMapInterface])

(def jsv_TYPE_ID (atom 0))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_TYPE_ID [] (JR/ensure-init jclinit-state jclinit) @jsv_TYPE_ID)
(defn jstatic_set_TYPE_ID [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TYPE_ID v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_TYPE_ID 10)
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :basicItemData nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :imageFileName nil)
  (JR/fdefault this :mediaData nil)
  (JR/fdefault this :itemInterface nil)
  (JR/fdefault this :downloadableItemVector nil)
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
  (let [o (JR/alloc 'InventoryItemView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jinit_2 [this p_transformInfoInterface p_empty]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface) l_empty (volatile! p_empty)]
        (HttpStoreComponentView/jinit_1 this @l_transformInfoInterface) (jinitfields this)
        (JR/fset this :request (JR/invoke (JR/invoke this :jm_getPageContext_0) :jm_getRequest_0)))
  this)

(defn jnew_2 [p_transformInfoInterface p_empty ]
  (let [o (JR/alloc 'InventoryItemView)] (jinit_2 o p_transformInfoInterface p_empty) o))

    
(defn jm_getTypeId_0 [this]
  (let []
        (InventoryItemView/jstatic_TYPE_ID)))

    
(defn jm_getFormData_0 [this]
  (let [ l_imageFileItemObject (volatile! nil) l_fileItem (volatile! nil) l_pathData (volatile! nil) l_pathUtil (volatile! nil) l_stringBuffer (volatile! nil)]
        (JR/invoke this :jm_setRequestHashMap_1 (JR/invoke (MultipartRequestParams/jnew_1 (JR/fget this :request)) :jm_toHashMap_0))
        (vreset! l_imageFileItemObject (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/fget (JR/fget this :basicItemData) :IMAGE)))
        (if (JR/invoke (JR/scall 'HttpFileUploadUtil :jm_getInstance_0) :jm_isValid_1 @l_imageFileItemObject)
            (do
            (vreset! l_fileItem @l_imageFileItemObject)
            (if (and (some? @l_fileItem) (> (JR/invoke @l_fileItem :jm_getSize_0) 1))
                (do
                (JR/fset this :imageFileName (JR/invoke (JR/scall 'HttpRequestUtil :jm_getInstance_0) :jm_generateFileName_1 (JR/invoke @l_fileItem :jm_getName_0)))
                (vreset! l_pathData (JR/scall 'AbPathData :jm_getInstance_0))
                (vreset! l_pathUtil (JR/scall 'PathUtil :jm_getInstance_0))
                (JR/fset this :mediaData (JR/scall 'MediaData :jm_get_1 (JR/invoke @l_pathData :jm_getExtension_1 (JR/fget this :imageFileName))))
                (JR/fset this :imageFileName (JR/invoke @l_pathUtil :jm_getWithoutExtension_1 (JR/fget this :imageFileName)))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :VIEWERROR))
                    (do
                    (vreset! l_stringBuffer (StringMaker/jnew_0))
                    (JR/invoke @l_stringBuffer :jm_append_1 "Uploaded File Data: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/fget this :imageFileName))
                    (JR/invoke @l_stringBuffer :jm_append_1 " Extension: ")
                    (JR/invoke @l_stringBuffer :jm_append_1 (JR/invoke (JR/fget this :mediaData) :jm_getName_0))
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/to-string-of @l_stringBuffer) this "getFormData()")))))))
        (JR/fset this :itemInterface (BasicItem/jnew_1 (JR/invoke this :jm_getRequestHashMap_0)))))

    
(defn jm_addDomNodeInterfaces_0 [this]
  (let [ l_vector (volatile! nil) l_downloadableItem (volatile! nil) l_size (volatile! nil) l_index (volatile! nil)]
        (vreset! l_vector (BasicArrayListD/jnew_0))
        (vreset! l_downloadableItem nil)
        (vreset! l_size (JR/invoke (JR/fget this :downloadableItemVector) :jm_size_0))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_downloadableItem (JR/invoke (JR/fget this :downloadableItemVector) :jm_get_1 @l_index))
            (JR/invoke @l_vector :jm_add_1 (DownloadableItemView/jnew_1 @l_downloadableItem))))
        (JR/invoke this :jm_addDomNodeInterface_1 (BasicItemView/jnew_2 (JR/fget this :itemInterface) @l_vector))))

    
(defn jm_getItemInterface_0 [this]
  (let []
        (JR/fget this :itemInterface)))

    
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

    
(defn jm_processImageFiles_0 [this]
  (let [ l_set (volatile! nil) l_fieldNameArray (volatile! nil) l_size (volatile! nil) l_fieldName (volatile! nil) l_storeFrontInterface (volatile! nil) l_inventoryUploadMediaUtil (volatile! nil) l_fileItem (volatile! nil) l_index (volatile! nil)]
        (vreset! l_set (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_keySet_0))
        (vreset! l_fieldNameArray (JR/invoke @l_set :jm_toArray_0))
        (vreset! l_size (JR/alen @l_fieldNameArray))
        (do (vreset! l_index 0)
            (JR/jfor false false (< @l_index @l_size) (do (JR/vinc l_index 1 :int false))
            (vreset! l_fieldName (JR/aget* @l_fieldNameArray @l_index))
            (if (== (JR/invoke @l_fieldName :jm_compareTo_1 (JR/fget (JR/fget this :basicItemData) :IMAGE)) 0)
                (do
                (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 (JR/invoke (JR/invoke this :jm_getWeblisketSession_0) :jm_getStoreName_0)))
                (vreset! l_inventoryUploadMediaUtil (InventoryUploadMediaUtil/jnew_2 @l_storeFrontInterface (JR/fget this :itemInterface)))
                (vreset! l_fileItem (JR/invoke (JR/invoke this :jm_getRequestHashMap_0) :jm_get_1 (JR/fget (JR/fget this :basicItemData) :IMAGE)))
                (JR/fset this :itemInterface (JR/invoke @l_inventoryUploadMediaUtil :jm_saveFiles_3 (JR/invoke @l_fileItem :jm_get_0) (JR/fget this :imageFileName) (JR/fget this :mediaData)))))))))

    
(defn jm_setRequestHashMap_1 [this p_requestHashMap]
  (let [ l_requestHashMap (volatile! p_requestHashMap)]
        (JR/fset this :requestHashMap @l_requestHashMap)))
(JR/signature 'InventoryItemView :jm_setRequestHashMap_1 "Ljava/util/HashMap;" 'jm_setRequestHashMap_1)

    
(defn jm_getRequestHashMap_0 [this]
  (let []
        (JR/fget this :requestHashMap)))



