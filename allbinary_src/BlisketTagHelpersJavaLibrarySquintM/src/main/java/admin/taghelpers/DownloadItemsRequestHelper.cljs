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

(ns DownloadItemsRequestHelper (:require-macros [JR]))

(JR/register 'DownloadItemsRequestHelper 'ModifyTable '[])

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

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext) l_inventoryTag (volatile! nil) l_inventoryItemViewParentTagHelper (volatile! nil) l_downloadableInventoryItemView (volatile! nil)]
    (ModifyTable/jinit_0 this) (jinitfields this)
        (vreset! l_inventoryTag (JR/invoke @l_hashMap :jm_get_1 (JR/sget 'AbTagData "PARENT")))
        (vreset! l_inventoryItemViewParentTagHelper (JR/scall 'InventoryItemViewParentTagHelper :jm_getInstance_0))
        (vreset! l_downloadableInventoryItemView (JR/invoke @l_inventoryItemViewParentTagHelper :jm_getDownloadableInventoryItemView_1 @l_inventoryTag))
        (JR/fset this :downloadableItem (JR/invoke @l_downloadableInventoryItemView :jm_getDownloadableItem_0)))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'DownloadItemsRequestHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_insert_0 [this]
  (let [ l_vector (volatile! nil) l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_vector (JR/invoke (JR/fget this :downloadableItem) :jm_toVector_0))
            (JR/invoke (JR/invoke (JR/scall 'DownloadItemsEntityFactory :jm_getInstance_0) :jm_getDownloadItemsEntityInstance_0) :jm_insert_1 @l_vector)
            (vreset! l_success (str (JR/s (str (JR/s "Successfully inserted ") (JR/s (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0)))) (JR/s " into downloaditems table")))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "insert()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error (str (JR/s (str (JR/s "Failed to insert ") (JR/s (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0)))) (JR/s " into downloaditems table")))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "inserts()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_delete_0 [this]
  (let [ l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (JR/invoke (JR/invoke (JR/scall 'DownloadItemsEntityFactory :jm_getInstance_0) :jm_getDownloadItemsEntityInstance_0) :jm_delete_1 (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0))
            (vreset! l_success "Successfully deleted")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "delete()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to delete")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "delete()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_update_0 [this]
  (let [ l_success (volatile! nil) l_values (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Update Successful")
            (vreset! l_values (JR/invoke (JR/fget this :downloadableItem) :jm_toHashMap_0))
            (JR/invoke (JR/invoke (JR/scall 'DownloadItemsEntityFactory :jm_getInstance_0) :jm_getDownloadItemsEntityInstance_0) :jm_update_1 @l_values)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (str (JR/s (str (JR/s (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0)) (JR/s (JR/fget (JR/scall 'CommonSeps :jm_getInstance_0) :SPACE)))) (JR/s @l_success)) this "update()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error (str (JR/s "Failed to update: ") (JR/s (JR/invoke (JR/fget this :downloadableItem) :jm_getId_0))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "update()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))



