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
;; package taghelpers

(ns InventoryHelper (:require-macros [JR]))

(JR/register 'InventoryHelper 'TagHelper '[])

(def jclinit-state (atom 0))
(declare jclinit)

(defn jclinit_p1 []
  (let [this nil]
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  (JR/fdefault this :logUtil nil)
  (JR/fdefault this :basicItemData nil)
  (JR/fdefault this :weblisketSession nil)
  (JR/fdefault this :response nil)
  (JR/fdefault this :request nil)
  (JR/fdefault this :streetAddress nil)
  (JR/fdefault this :id nil)
  (JR/fdefault this :searchRequest nil)
    (JR/fset this :logUtil (JR/scall 'LogUtil :jm_getInstance_0))
    (JR/fset this :basicItemData (JR/scall 'BasicItemData :jm_getInstance_0))
  this)

    
(defn jinit_2 [this p_propertiesHashMap p_pageContext]
  (let [ l_propertiesHashMap (volatile! p_propertiesHashMap) l_pageContext (volatile! p_pageContext) l_storeName (volatile! nil) l_xslFile (volatile! nil) l_storeFrontInterface (volatile! nil) l_contentType (volatile! nil) l_searchParams (volatile! nil)]
    (TagHelper/jinit_0 this) (jinitfields this)
        (JR/fset this :response (JR/invoke @l_pageContext :jm_getResponse_0))
        (JR/fset this :request (JR/invoke @l_pageContext :jm_getRequest_0))
        (vreset! l_storeName (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/fget (JR/scall 'StoreFrontData :jm_getInstance_0) :NAME)))
        (vreset! l_xslFile (JR/invoke @l_propertiesHashMap :jm_get_1 (JR/fget (JR/scall 'TransformInfoData :jm_getInstance_0) :TEMPLATEFILENAME)))
        (if (some? @l_storeName)
            (do
            (vreset! l_storeFrontInterface (JR/scall 'StoreFrontFactory :jm_getInstance_1 @l_storeName))
            (vreset! l_contentType (JR/invoke (JR/scall 'AcceptableResponseGenerator :jm_getInstance_0) :jm_get_1 (JR/fget this :request)))
            (vreset! l_searchParams (SearchParams/jnew_1 (JR/fget this :request)))
            (JR/fset this :searchRequest (SearchRequest/jnew_6 @l_storeFrontInterface @l_searchParams @l_xslFile @l_contentType @l_propertiesHashMap @l_pageContext))))
        (JR/invoke this :jm_getFormData_0))
  this)

(defn jnew_2 [p_propertiesHashMap p_pageContext ]
  (let [o (JR/alloc 'InventoryHelper)] (jinit_2 o p_propertiesHashMap p_pageContext) o))

    
(defn jm_getFormData_0 [this]
  (let []
        (JR/fset this :id (JR/invoke (JR/fget this :request) :jm_getParameter_1 (JR/fget (JR/fget this :basicItemData) :ID)))))

    
(defn jm_viewSummary_0 [this]
  (let [ l_inventoryViewSearchInterface (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_inventoryViewSearchInterface (JR/scall 'InventoryViewFactory :jm_getInstance_1 (JR/fget this :searchRequest)))
            (vreset! l_result (JR/invoke @l_inventoryViewSearchInterface :jm_getProduct_1 (JR/fget this :id)))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Successfull Inventory View Summary" this "viewSummary()")))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to View Summary")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "viewSummary()" @l_e)))
            (JR/jreturn (str (JR/s (str (JR/s (str (JR/s (str (JR/s @l_error) (JR/s "<br>"))) (JR/s "Exception: "))) (JR/s @l_e))) (JR/s "<br>")))) :else (throw jt))))))))

    
(defn jm_search_0 [this]
  (let [ l_stringUtil (volatile! nil) l_keywords (volatile! nil) l_inventoryViewSearchInterface (volatile! nil) l_result (volatile! nil) l_error (volatile! nil) l_e (volatile! nil)](JR/method
        (try (do
            (vreset! l_stringUtil (JR/scall 'StringUtil :jm_getInstance_0))
            (vreset! l_keywords (JR/invoke (JR/invoke (JR/invoke (JR/fget this :searchRequest) :jm_getParams_0) :jm_get_0) :jm_get_1 (JR/fget (JR/fget this :basicItemData) :KEYWORDS)))
            (if (or (nil? @l_keywords) (== (JR/invoke @l_keywords :jm_compareTo_1 (JR/fget @l_stringUtil :EMPTY_STRING)) 0))
                (do
                (JR/jreturn "Please enter a keyword in the search field above the Search button.")))
            (vreset! l_inventoryViewSearchInterface (JR/scall 'InventoryViewFactory :jm_getInstance_1 (JR/fget this :searchRequest)))
            (vreset! l_result (JR/invoke @l_inventoryViewSearchInterface :jm_searchSingleDynamicPage_0))
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGS))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_putF_3 "Successful Inventory Dynamic Search" this "searchSingleDynamicPage()")))
            (JR/jreturn @l_result))
            (catch :default jt (let [je (JR/caught jt)] (cond
                (JR/instance-of je java.lang.Exception) (do (vreset! l_e je)
            (vreset! l_error "Failed to search Inventory by keyword")
            (if (JR/invoke (JR/sget 'LogConfigTypes "LOGGING") :jm_contains_1 (JR/fget (JR/scall 'LogConfigTypeFactory :jm_getInstance_0) :SQLTAGSERROR))
                (do
                (JR/invoke (JR/fget this :logUtil) :jm_put_4 (JR/fget (JR/fget this :commonStrings) :EXCEPTION) this "searchSingleDynamicPage()" @l_e)))
            (JR/jreturn (str (JR/s (str (JR/s (str (JR/s (str (JR/s @l_error) (JR/s "<br>"))) (JR/s "Exception: "))) (JR/s @l_e))) (JR/s "<br>")))) :else (throw jt))))))))



