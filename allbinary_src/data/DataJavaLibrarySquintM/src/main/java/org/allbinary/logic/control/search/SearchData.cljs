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
;; package org.allbinary.logic.control.search

(ns SearchData (:require-macros [JR]))

(JR/register 'SearchData nil '[])

(def jsv_TOTAL_NUMBER_PAGES (atom nil))
(def jsv_TOTAL_NUMBER_ITEMS_ON_THIS_PAGE (atom nil))
(def jsv_TOTAL_NUMBER_ITEMS (atom nil))
(def jsv_DEFAULT_PAGE_LENGTH (atom 0))
(def jsv_GENERATESTATICPAGES (atom nil))
(def jsv_SEARCHBYSUMMARY (atom nil))
(def jsv_SEARCHBYDESCRIPTION (atom nil))
(def jsv_SEARCHBYCATEGORY (atom nil))
(def jsv_SEARCHCATEGORIES (atom nil))
(def jsv_FILENAME (atom nil))
(def jsv_COLUMNNAME (atom nil))
(def jsv_COLUMNVALUE (atom nil))
(def jsv_PARAMS (atom nil))
(def jsv_LENGTH (atom nil))
(def jsv_ORDER (atom nil))
(def jsv_PAGE (atom nil))
(def jsv_FIELDS (atom nil))
(def jsv_FIELD (atom nil))
(def jsv_SORTBY (atom nil))
(def jsv_TYPE (atom nil))
(def jsv_PAGE_INFO (atom nil))
(def jsv_SEARCH (atom nil))
(def jsv_MAKEPUBLIC (atom nil))
(def jclinit-state (atom 0))
(declare jclinit)
(defn jstatic_TOTAL_NUMBER_PAGES [] (JR/ensure-init jclinit-state jclinit) @jsv_TOTAL_NUMBER_PAGES)
(defn jstatic_set_TOTAL_NUMBER_PAGES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TOTAL_NUMBER_PAGES v))
(defn jstatic_TOTAL_NUMBER_ITEMS_ON_THIS_PAGE [] (JR/ensure-init jclinit-state jclinit) @jsv_TOTAL_NUMBER_ITEMS_ON_THIS_PAGE)
(defn jstatic_set_TOTAL_NUMBER_ITEMS_ON_THIS_PAGE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TOTAL_NUMBER_ITEMS_ON_THIS_PAGE v))
(defn jstatic_TOTAL_NUMBER_ITEMS [] (JR/ensure-init jclinit-state jclinit) @jsv_TOTAL_NUMBER_ITEMS)
(defn jstatic_set_TOTAL_NUMBER_ITEMS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TOTAL_NUMBER_ITEMS v))
(defn jstatic_DEFAULT_PAGE_LENGTH [] (JR/ensure-init jclinit-state jclinit) @jsv_DEFAULT_PAGE_LENGTH)
(defn jstatic_set_DEFAULT_PAGE_LENGTH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_DEFAULT_PAGE_LENGTH v))
(defn jstatic_GENERATESTATICPAGES [] (JR/ensure-init jclinit-state jclinit) @jsv_GENERATESTATICPAGES)
(defn jstatic_set_GENERATESTATICPAGES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_GENERATESTATICPAGES v))
(defn jstatic_SEARCHBYSUMMARY [] (JR/ensure-init jclinit-state jclinit) @jsv_SEARCHBYSUMMARY)
(defn jstatic_set_SEARCHBYSUMMARY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SEARCHBYSUMMARY v))
(defn jstatic_SEARCHBYDESCRIPTION [] (JR/ensure-init jclinit-state jclinit) @jsv_SEARCHBYDESCRIPTION)
(defn jstatic_set_SEARCHBYDESCRIPTION [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SEARCHBYDESCRIPTION v))
(defn jstatic_SEARCHBYCATEGORY [] (JR/ensure-init jclinit-state jclinit) @jsv_SEARCHBYCATEGORY)
(defn jstatic_set_SEARCHBYCATEGORY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SEARCHBYCATEGORY v))
(defn jstatic_SEARCHCATEGORIES [] (JR/ensure-init jclinit-state jclinit) @jsv_SEARCHCATEGORIES)
(defn jstatic_set_SEARCHCATEGORIES [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SEARCHCATEGORIES v))
(defn jstatic_FILENAME [] (JR/ensure-init jclinit-state jclinit) @jsv_FILENAME)
(defn jstatic_set_FILENAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FILENAME v))
(defn jstatic_COLUMNNAME [] (JR/ensure-init jclinit-state jclinit) @jsv_COLUMNNAME)
(defn jstatic_set_COLUMNNAME [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_COLUMNNAME v))
(defn jstatic_COLUMNVALUE [] (JR/ensure-init jclinit-state jclinit) @jsv_COLUMNVALUE)
(defn jstatic_set_COLUMNVALUE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_COLUMNVALUE v))
(defn jstatic_PARAMS [] (JR/ensure-init jclinit-state jclinit) @jsv_PARAMS)
(defn jstatic_set_PARAMS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PARAMS v))
(defn jstatic_LENGTH [] (JR/ensure-init jclinit-state jclinit) @jsv_LENGTH)
(defn jstatic_set_LENGTH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_LENGTH v))
(defn jstatic_ORDER [] (JR/ensure-init jclinit-state jclinit) @jsv_ORDER)
(defn jstatic_set_ORDER [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_ORDER v))
(defn jstatic_PAGE [] (JR/ensure-init jclinit-state jclinit) @jsv_PAGE)
(defn jstatic_set_PAGE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PAGE v))
(defn jstatic_FIELDS [] (JR/ensure-init jclinit-state jclinit) @jsv_FIELDS)
(defn jstatic_set_FIELDS [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FIELDS v))
(defn jstatic_FIELD [] (JR/ensure-init jclinit-state jclinit) @jsv_FIELD)
(defn jstatic_set_FIELD [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_FIELD v))
(defn jstatic_SORTBY [] (JR/ensure-init jclinit-state jclinit) @jsv_SORTBY)
(defn jstatic_set_SORTBY [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SORTBY v))
(defn jstatic_TYPE [] (JR/ensure-init jclinit-state jclinit) @jsv_TYPE)
(defn jstatic_set_TYPE [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_TYPE v))
(defn jstatic_PAGE_INFO [] (JR/ensure-init jclinit-state jclinit) @jsv_PAGE_INFO)
(defn jstatic_set_PAGE_INFO [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_PAGE_INFO v))
(defn jstatic_SEARCH [] (JR/ensure-init jclinit-state jclinit) @jsv_SEARCH)
(defn jstatic_set_SEARCH [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_SEARCH v))
(defn jstatic_MAKEPUBLIC [] (JR/ensure-init jclinit-state jclinit) @jsv_MAKEPUBLIC)
(defn jstatic_set_MAKEPUBLIC [v] (JR/ensure-init jclinit-state jclinit) (reset! jsv_MAKEPUBLIC v))

(defn jclinit_p1 []
  (let [this nil]
    (reset! jsv_TOTAL_NUMBER_PAGES "SEARCHDATA_TOTALNUMBEROFPAGES")
    (reset! jsv_TOTAL_NUMBER_ITEMS_ON_THIS_PAGE "SEARCHDATA_TOTALNUMBEROFITEMSONTHISPAGE")
    (reset! jsv_TOTAL_NUMBER_ITEMS "SEARCHDATA_TOTALNUMBEROFITEMS")
    (reset! jsv_DEFAULT_PAGE_LENGTH 10)
    (reset! jsv_GENERATESTATICPAGES "Generate Static Pages")
    (reset! jsv_SEARCHBYSUMMARY "Search By Summary")
    (reset! jsv_SEARCHBYDESCRIPTION "Search By Description")
    (reset! jsv_SEARCHBYCATEGORY "Search By Category")
    (reset! jsv_SEARCHCATEGORIES "Search Categories")
    (reset! jsv_FILENAME "SEARCHDATA_BASEFILENAME")
    (reset! jsv_COLUMNNAME "COLUMN_NAME")
    (reset! jsv_COLUMNVALUE "COLUMN_VALUE")
    (reset! jsv_PARAMS "SEARCHDATA_PARAMS")
    (reset! jsv_LENGTH "SEARCHDATA_LENGTH")
    (reset! jsv_ORDER "SEARCHDATA_ORDER")
    (reset! jsv_PAGE "SEARCHDATA_PAGE")
    (reset! jsv_FIELDS "SEARCHDATA_FIELDS")
    (reset! jsv_FIELD "SEARCHDATA_FIELD")
    (reset! jsv_SORTBY "SEARCHDATA_SORTBY")
    (reset! jsv_TYPE "SEARCHDATA_TYPE")
    (reset! jsv_PAGE_INFO "pageInfo")
    (reset! jsv_SEARCH "search")
    (reset! jsv_MAKEPUBLIC "Make Public")
    nil))

(defn jclinit [] (jclinit_p1) nil)

(defn jinitfields [this]
  this)

    
(defn jinit_0 [this]
  (let []
    nil (jinitfields this)
        nil)
  this)

(defn jnew_0 []
  (let [o (JR/alloc 'SearchData)] (jinit_0 o) o))



