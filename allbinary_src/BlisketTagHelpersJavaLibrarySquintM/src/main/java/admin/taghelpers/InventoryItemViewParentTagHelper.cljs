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
;; package admin.taghelpers

(ns InventoryItemViewParentTagHelper (:require-macros [JR]))

(JR/register 'InventoryItemViewParentTagHelper nil '[])

(def jsv_instance (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_instance [] (JR/ensure-init jclinit-state jclinit) @jsv_instance)
(defn jstatic_set_instance [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_instance v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_instance (InventoryItemViewParentTagHelper/jnew_0))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

(defn jinit_0 [this]
  nil
  (jinitfields this))

(defn jnew_0 []
  (let [o (JR/alloc 'InventoryItemViewParentTagHelper)] (jinit_0 o) o))

    
(defn jm_getInstance_0 []
  (let [this nil]
        (InventoryItemViewParentTagHelper/jstatic_instance)))

    
(defn jm_getInventoryItemView_1 [this p_inventoryTag]
  (let [ l_inventoryTag (volatile! p_inventoryTag) l_validationViewHelper (volatile! nil) l_viewObject (volatile! nil) l_stringBuffer (volatile! nil)]
        (if (some? @l_inventoryTag)
            (do
            (JR/invoke this :jm_checkForValidationViewHelper_1 (JR/invoke @l_inventoryTag :jm_getHelper_0))
            (vreset! l_validationViewHelper (JR/invoke @l_inventoryTag :jm_getHelper_0))
            (vreset! l_viewObject (JR/invoke @l_validationViewHelper :jm_getViewObject_0))
            (if (not (== (JR/invoke @l_viewObject :jm_getTypeId_0) (JR/sget 'InventoryItemView "TYPE_ID")))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Must have ")
                (JR/invoke @l_stringBuffer :jm_append_1 "InventoryItemView and not: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name (JR/invoke @l_inventoryTag :jm_getHelper_0)))
                (JR/jthrow (JR/jvm-new java.lang.Exception (JR/to-string-of @l_stringBuffer)))))
            @l_viewObject)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Must have parent tag."))))))
(JR/signature 'InventoryItemViewParentTagHelper :jm_getInventoryItemView_1 "Ltags/HelperTag;" 'jm_getInventoryItemView_1)

    
(defn jm_getDownloadableInventoryItemView_1 [this p_inventoryTag]
  (let [ l_inventoryTag (volatile! p_inventoryTag) l_validationViewHelper (volatile! nil) l_viewObject (volatile! nil) l_stringBuffer (volatile! nil)]
        (if (some? @l_inventoryTag)
            (do
            (JR/invoke this :jm_checkForValidationViewHelper_1 (JR/invoke @l_inventoryTag :jm_getHelper_0))
            (vreset! l_validationViewHelper (JR/invoke @l_inventoryTag :jm_getHelper_0))
            (vreset! l_viewObject (JR/invoke @l_validationViewHelper :jm_getViewObject_0))
            (if (not (== (JR/invoke @l_viewObject :jm_getTypeId_0) (JR/sget 'DownloadableInventoryItemView "TYPE_ID")))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Must have ")
                (JR/invoke @l_stringBuffer :jm_append_1 "DownloadableInventoryItemView and not: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name (JR/invoke @l_inventoryTag :jm_getHelper_0)))
                (JR/jthrow (JR/jvm-new java.lang.Exception (JR/to-string-of @l_stringBuffer)))))
            @l_viewObject)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Must have parent tag."))))))
(JR/signature 'InventoryItemViewParentTagHelper :jm_getDownloadableInventoryItemView_1 "Ltags/HelperTag;" 'jm_getDownloadableInventoryItemView_1)

    
(defn jm_getRequestMapInterface_1 [this p_inventoryTag]
  (let [ l_inventoryTag (volatile! p_inventoryTag) l_validationViewHelper (volatile! nil) l_viewObject (volatile! nil) l_stringBuffer (volatile! nil)]
        (if (some? @l_inventoryTag)
            (do
            (JR/invoke this :jm_checkForValidationViewHelper_1 (JR/invoke @l_inventoryTag :jm_getHelper_0))
            (vreset! l_validationViewHelper (JR/invoke @l_inventoryTag :jm_getHelper_0))
            (vreset! l_viewObject (JR/invoke @l_validationViewHelper :jm_getViewObject_0))
            (if (and (not (== (JR/invoke @l_viewObject :jm_getTypeId_0) (JR/sget 'InventoryItemView "TYPE_ID"))) (not (== (JR/invoke @l_viewObject :jm_getTypeId_0) (JR/sget 'DownloadableInventoryItemView "TYPE_ID"))))
                (do
                (vreset! l_stringBuffer (StringMaker/jnew_0))
                (JR/invoke @l_stringBuffer :jm_append_1 "Must have ")
                (JR/invoke @l_stringBuffer :jm_append_1 "specific TYPE_ID and not: ")
                (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name (JR/invoke @l_inventoryTag :jm_getHelper_0)))
                (JR/jthrow (JR/jvm-new java.lang.Exception (JR/to-string-of @l_stringBuffer)))))
            @l_viewObject)
            (do
            (JR/jthrow (JR/jvm-new java.lang.Exception "Must have parent tag."))))))
(JR/signature 'InventoryItemViewParentTagHelper :jm_getRequestMapInterface_1 "Ltags/HelperTag;" 'jm_getRequestMapInterface_1)

    
(defn jm_checkForValidationViewHelper_1 [this p_helperObject]
  (let [ l_helperObject (volatile! p_helperObject) l_stringBuffer (volatile! nil)]
        (if (not (JR/instance-of @l_helperObject 'ValidationViewHelper))
            (do
            (vreset! l_stringBuffer (StringMaker/jnew_0))
            (JR/invoke @l_stringBuffer :jm_append_1 "Must have ")
            (JR/invoke @l_stringBuffer :jm_append_1 "ValidationViewHelper")
            (JR/invoke @l_stringBuffer :jm_append_1 "and not: ")
            (JR/invoke @l_stringBuffer :jm_append_1 (JR/class-name @l_helperObject))
            (JR/jthrow (JR/jvm-new java.lang.Exception (JR/to-string-of @l_stringBuffer)))))))
(JR/signature 'InventoryItemViewParentTagHelper :jm_checkForValidationViewHelper_1 "Ljava/lang/Object;" 'jm_checkForValidationViewHelper_1)



