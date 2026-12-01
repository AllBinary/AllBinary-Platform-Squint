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

(ns DeleteFileValidationView (:require-macros [JR]))

(JR/register 'DeleteFileValidationView 'DownloadableInventoryItemView '[ValidationComponentInterface])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :downloadItemId nil)
  this)

    
(defn jinit_1 [this p_transformInfoInterface]
  (let [ l_transformInfoInterface (volatile! p_transformInfoInterface)]
        (DownloadableInventoryItemView/jinit_2 this @l_transformInfoInterface (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING)) (jinitfields this)
        (JR/invoke this :jm_getFormData_0))
  this)

(defn jnew_1 [p_transformInfoInterface ]
  (let [o (JR/alloc 'DeleteFileValidationView)] (jinit_1 o p_transformInfoInterface) o))

    
(defn jm_getFormData_0 [this]
  (let [ l_hashMap (volatile! nil)]
        (vreset! l_hashMap (JR/invoke (RequestParams/jnew_1 (JR/fget this :request)) :jm_toHashMap_0))
        (if (nil? @l_hashMap)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "No Request Params Found"))))
        (JR/fset this :id (JR/invoke @l_hashMap :jm_get_1 (JR/fget (JR/fget this :basicItemData) :ID)))
        (JR/fset this :downloadItemId (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'DownloadItemData "ID")))))

    
(defn jm_isValid_0 [this]
  (let [ l_inventoryEntity (volatile! nil) l_downloadItemsEntity (volatile! nil) l_vector (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (if (or (nil? (JR/fget this :id)) (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isNumber_1 (JR/fget this :id))))
                (do
                (JR/jreturn false)))
            (vreset! l_inventoryEntity (JR/invoke (JR/scall 'InventoryEntityFactory :jm_getInstance_0) :jm_getInventoryEntityInstance_0))
            (JR/fset this :itemInterface (JR/invoke @l_inventoryEntity :jm_getItem_1 (JR/fget this :id)))
            (if (nil? (JR/fget this :itemInterface))
                (do
                (JR/jreturn false)))
            (vreset! l_downloadItemsEntity (JR/invoke (JR/scall 'DownloadItemsEntityFactory :jm_getInstance_0) :jm_getDownloadItemsEntityInstance_0))
            (vreset! l_vector (JR/invoke @l_downloadItemsEntity :jm_getForItem_2 (JR/fget this :id) (JR/fget this :downloadItemId)))
            (if (not (== (JR/invoke @l_vector :jm_size_0) 1))
                (do
                (JR/jreturn false)))
            (JR/jreturn true))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn false)) :else (throw jt))))))))

    
(defn jm_toValidationInfoDoc_0 [this]
  (let []
        nil))

    
(defn jm_toValidationInfoNode_1 [this p_document]
  (let [ l_document (volatile! p_document)]
        nil))
(JR/signature 'DeleteFileValidationView :jm_toValidationInfoNode_1 "Lorg/w3c/dom/Document;" 'jm_toValidationInfoNode_1)

    
(defn jm_validationInfo_0 [this]
  (let [ l_stringBuffer (volatile! nil) l_downloadItemsEntity (volatile! nil) l_vector (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (if (or (nil? (JR/fget this :id)) (not (JR/invoke (JR/scall 'StringValidationUtil :jm_getInstance_0) :jm_isNumber_1 (JR/fget this :id))))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Id is not valid.<br />")))
            (if (nil? (JR/invoke (JR/invoke (JR/scall 'InventoryEntityFactory :jm_getInstance_0) :jm_getInventoryEntityInstance_0) :jm_getItem_1 (JR/fget this :id)))
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "Item does not exist.<br />")))
            (vreset! l_downloadItemsEntity (JR/invoke (JR/scall 'DownloadItemsEntityFactory :jm_getInstance_0) :jm_getDownloadItemsEntityInstance_0))
            (vreset! l_vector (JR/invoke @l_downloadItemsEntity :jm_getForItem_2 (JR/fget this :id) (JR/fget this :downloadItemId)))
            (if (== (JR/invoke @l_vector :jm_size_0) 0)
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "DownloadItem does not exist.<br />")))
            (if (> (JR/invoke @l_vector :jm_size_0) 1)
                (do
                (JR/invoke @l_stringBuffer :jm_append_1 "To Many DownloadItems exist.<br />")))
            (JR/jreturn (JR/to-string-of @l_stringBuffer)))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (JR/jreturn "Unkown Validation Error.<br />")) :else (throw jt))))))))

    
(defn jm_getTransformInfoInterface_0 [this]
  (let []
        (JR/invoke-super 'DownloadableInventoryItemView this :jm_getTransformInfoInterface_0)))



