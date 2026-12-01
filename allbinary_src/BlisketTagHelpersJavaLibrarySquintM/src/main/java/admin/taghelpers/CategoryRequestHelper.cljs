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

(ns CategoryRequestHelper (:require-macros [JR]))

(JR/register 'CategoryRequestHelper 'ModifyTable '[])

(def jsv_categoryRequest (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_categoryRequest [] (JR/ensure-init jclinit-state jclinit) @jsv_categoryRequest)
(defn jstatic_set_categoryRequest [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_categoryRequest v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_categoryRequest (JR/to-string-of (JR/invoke (JR/invoke (JR/invoke (StringMaker/jnew_0) :jm_append_1 "<") :jm_append_1 (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :REQUEST)) :jm_append_1 ">")))
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :pageContext nil)
  (JR/fdefault this :hashMap nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :categoryLoaderInterface nil)
  (JR/fdefault this :categoryInterface nil)
  (JR/fdefault this :childCategoryInterface nil)
  (JR/fdefault this :transformInfoInterface nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_hashMap p_pageContext]
  (let [ l_hashMap (volatile! p_hashMap) l_pageContext (volatile! p_pageContext) l_e (volatile! nil)]
    (ModifyTable/jinit_0 this) (jinitfields this)
        (try (do
            (JR/fset this :request (JR/invoke @l_pageContext :jm_getRequest_0))
            (JR/fset this :pageContext @l_pageContext)
            (JR/fset this :hashMap @l_hashMap)
            (JR/invoke this :jm_getXmlData_0))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "CategoryRequestHelper()" @l_e)))) :else (throw jt))))))
  this)

(defn jnew_2 [p_hashMap p_pageContext ]
  (let [o (JR/alloc 'CategoryRequestHelper)] (jinit_2 o p_hashMap p_pageContext) o))

    
(defn jm_getXmlData_0 [this]
  (let [ l_map (volatile! nil) l_categoryData (volatile! nil) l_keys (volatile! nil) l_keyArray (volatile! nil) l_size (volatile! nil) l_xmlRequest (volatile! nil) l_index (volatile! nil) l_document (volatile! nil) l_requestNode (volatile! nil) l_parentCategoryNode (volatile! nil) l_categoryNode (volatile! nil) l_childCategoryNode (volatile! nil) l_e (volatile! nil)]
        (try (do
            (vreset! l_map (JR/invoke (JR/fget this :request) :jm_getParameterMap_0))
            (vreset! l_categoryData (JR/scall 'CategoryData :jm_getInstance_0))
            (vreset! l_keys (JR/invoke @l_map :jm_keySet_0))
            (vreset! l_keyArray (JR/invoke @l_keys :jm_toArray_0))
            (vreset! l_size (JR/alen @l_keyArray))
            (if (> @l_size 0)
                (do
                (vreset! l_xmlRequest (JR/aget* @l_keyArray 0))
                (vreset! l_index 1)
                (JR/jwhile true false (and (< @l_index @l_size) (not (JR/invoke @l_xmlRequest :jm_startsWith_1 (CategoryRequestHelper/jstatic_categoryRequest))))
                    (vreset! l_xmlRequest (JR/aget* @l_keyArray @l_index))
                    (if (JR/invoke @l_xmlRequest :jm_startsWith_1 (CategoryRequestHelper/jstatic_categoryRequest))
                        (do
                        (JR/jbreak))))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_xmlRequest this "getXmlData()")))
                (vreset! l_document (JR/scall 'DomDocumentHelper :jm_create_1 @l_xmlRequest))
                (vreset! l_requestNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_categoryData :REQUEST) (JR/invoke @l_document :jm_getChildNodes_0)))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_document) this "getXmlData()")))
                (JR/invoke this :jm_setCategoryLoader_1 @l_requestNode)
                (vreset! l_parentCategoryNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_categoryData :PARENT) (JR/invoke @l_requestNode :jm_getChildNodes_0)))
                (vreset! l_categoryNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget @l_categoryData :NAME) (JR/invoke @l_parentCategoryNode :jm_getChildNodes_0)))
                (JR/fset this :categoryInterface (JR/invoke (StoreCategoryFactory/jnew_1 (JR/fget this :transformInfoInterface)) :jm_getRootInstanceFromNode_1 @l_categoryNode))
                (JR/fset this :categoryInterface (JR/invoke (JR/fget this :categoryLoaderInterface) :jm_get_1 (JR/fget this :categoryInterface)))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                    (do
                    (JR/invoke (JR/fget this :categoryInterface) :jm_log_0)
                    (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Loaded Parent Category" this "getXmlData()")))
                (vreset! l_childCategoryNode (JR/scall 'DomSearchHelper :jm_getNodeNoThrow_2 (JR/fget @l_categoryData :NAME) (JR/invoke @l_requestNode :jm_getChildNodes_0)))
                (if (some? @l_childCategoryNode)
                    (do
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                        (do
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Loading Child Category" this "getXmlData()")))
                    (JR/fset this :childCategoryInterface (JR/invoke (StoreCategoryFactory/jnew_1 (JR/fget this :transformInfoInterface)) :jm_getInstance_1 @l_childCategoryNode))
                    (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPER))
                        (do
                        (JR/invoke (JR/fget this :childCategoryInterface) :jm_log_0)
                        (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Loaded Child Category" this "getXmlData()"))))
                    (do
                    (JR/fset this :childCategoryInterface (JR/fget this :categoryInterface)))))))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :TAGHELPERERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "getXmlData()" @l_e)))) :else (throw jt)))))))

    
(defn jm_setCategoryLoader_1 [this p_requestNode]
  (let [ l_requestNode (volatile! p_requestNode) l_storeNameNode (volatile! nil) l_storeName (volatile! nil) l_storeFrontInterface (volatile! nil) l_storeCategoryFactory (volatile! nil)]
        (vreset! l_storeNameNode (JR/scall 'DomSearchHelper :jm_getNode_2 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME) (JR/invoke @l_requestNode :jm_getChildNodes_0)))
        (if (some? @l_storeNameNode)
            (do
            (vreset! l_storeName (JR/scall 'DomNodeHelper :jm_getTextNodeValue_1 @l_storeNameNode))
            (if (some? @l_storeName)
                (do
                (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 @l_storeName))
                (JR/fset this :transformInfoInterface (TransformInfoBasic/jnew_3 @l_storeFrontInterface (JR/fget this :hashMap) (JR/fget this :pageContext)))
                (if (nil? (JR/fget this :transformInfoInterface))
                    (do
                    (JR/jthrow (JR/jvm-new java.lang.Exception "TransformInfo null"))))
                (vreset! l_storeCategoryFactory (StoreCategoryFactory/jnew_1 (JR/fget this :transformInfoInterface)))
                (JR/fset this :categoryLoaderInterface (JR/scall 'CategoryLoaderFactory :jm_getInstance_1 @l_storeCategoryFactory)))
                (do
                (JR/jthrow (JR/jvm-new java.lang.Exception (str (JR/s "Store Name Error: ") (JR/s @l_storeName))))))))))
(JR/signature 'CategoryRequestHelper :jm_setCategoryLoader_1 "Lorg/w3c/dom/Node;" 'jm_setCategoryLoader_1)

    
(defn jm_insert_0 [this]
  (let [ l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "Successfully Added the following to the Category table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "inserting" this "insert()")))
            (JR/invoke (JR/fget this :categoryLoaderInterface) :jm_insert_2 (JR/fget this :categoryInterface) (JR/fget this :childCategoryInterface))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "insert()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to add item to Category")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "insert()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_delete_0 [this]
  (let [ l_success (volatile! nil) l_error (volatile! nil) l_e2 (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success (str (JR/s (str (JR/s (str (JR/s "Successfully Removed ") (JR/s (JR/fget (JR/scall 'CategoryData :jm_getInstance_0) :NAME)))) (JR/s "="))) (JR/s (JR/invoke (JR/fget this :childCategoryInterface) :jm_getPath_0))))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Deleting" this "delete()")))
            (JR/invoke (JR/fget this :categoryLoaderInterface) :jm_delete_2 (JR/fget this :categoryInterface) (JR/fget this :childCategoryInterface))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "delete()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (try (do
                (vreset! l_error (str (JR/s "Failed to remove category: ") (JR/s (JR/invoke (JR/fget this :childCategoryInterface) :jm_getPath_0))))
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "delete()" @l_e)))
                (JR/jreturn @l_error))
                (catch :default jt (let [je (JR/caught jt)] (cond
                    (JR/instance-of je java.lang.Exception) (do (vreset! l_e2 je)
                (vreset! l_error "Failed to remove category and show the path of the failed category")
                (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                    (do
                    (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "delete()" @l_e2)))
                (JR/jreturn @l_error)) :else (throw jt)))))) :else (throw jt))))))))

    
(defn jm_viewCategory_0 [this]
  (let [ l_document (volatile! nil) l_xmlString (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_document (JR/invoke (CategoryComponent/jnew_1 (JR/fget this :childCategoryInterface)) :jm_toXmlDoc_0))
            (vreset! l_xmlString (JR/scall 'XmlDocumentHelper :jm_toString_1 @l_document))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_xmlString this "viewCategory()")))
            (JR/jreturn @l_xmlString))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to get Category")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "viewCategory()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_viewCategories_0 [this]
  (let [ l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success (JR/fget (JR/scall 'StringUtil :jm_getInstance_0) :EMPTY_STRING))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "viewCategories()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to view Categories table")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "viewCategories()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))

    
(defn jm_update_0 [this]
  (let [ l_success (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_success "New Item Successfully added")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 @l_success this "update()")))
            (JR/jreturn @l_success))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to add Item")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "update()" @l_e)))
            (JR/jreturn @l_error)) :else (throw jt))))))))



