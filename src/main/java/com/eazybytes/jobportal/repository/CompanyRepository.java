package com.eazybytes.jobportal.repository;

import com.eazybytes.jobportal.entity.Company;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.math.BigDecimal;
import java.util.List;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

   // 1. Explicit JPQL query
   @Query("SELECT DISTINCT c FROM Company c JOIN FETCH c.jobs j WHERE j.status = :status")
   List<Company> findAllWithJobsByStatus(@Param("status") String status);

   // 2. Maps to @NamedQuery("Company.fetchCompaniesWithJobsByStatus") in Company entity
   List<Company> fetchCompaniesWithJobsByStatus(@Param("status") String status);

   @CacheEvict(value = "companies", allEntries = true)
   void deleteById(Long id);

   @CacheEvict(value = "companies", allEntries = true)
   Company save(Company entity);

   // 3. Native SQL query
   @Query(value = "SELECT DISTINCT c.* FROM COMPANIES c JOIN JOBS j ON c.ID = j.COMPANY_ID WHERE j.STATUS = ?1",
           nativeQuery = true)
   List<Company> findAllWithJobsByStatusNative(String status);

   // 4. Maps to @NamedNativeQuery("Company.fetchCompaniesWithJobsByStatusNative") in Company entity
   List<Company> fetchCompaniesWithJobsByStatusNative(String status);


   // 5. Fixed UPDATE query with missing @Query annotation
   @CacheEvict(value = "companies", allEntries = true)
   @Modifying(clearAutomatically = true, flushAutomatically = true)
   @Query("UPDATE Company c SET c.name = :name, c.logo = :logo, c.industry = :industry, " +
           "c.size = :size, c.rating = :rating, c.locations = :locations, " +
           "c.founded = :founded, c.description = :description, " +
           "c.employees = :employees, c.website = :website WHERE c.id = :id")
   int updateCompanyDetails(
           @Param("id") Long id,
           @Param("name") String name,
           @Param("logo") String logo,
           @Param("industry") String industry,
           @Param("size") String size,
           @Param("rating") BigDecimal rating,
           @Param("locations") String locations,
           @Param("founded") Integer founded,
           @Param("description") String description,
           @Param("employees") Integer employees,
           @Param("website") String website
   );

}