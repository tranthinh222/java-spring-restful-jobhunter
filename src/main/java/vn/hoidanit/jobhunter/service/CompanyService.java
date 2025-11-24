package vn.hoidanit.jobhunter.service;

import org.springframework.stereotype.Service;
import vn.hoidanit.jobhunter.domain.Company;
import vn.hoidanit.jobhunter.repository.CompanyRepository;

import java.util.List;
import java.util.Optional;

@Service
public class CompanyService {
    final private CompanyRepository companyRepository;

    public CompanyService(CompanyRepository companyRepository) {
        this.companyRepository = companyRepository;
    }

    public Company createCompany(Company company){
        return companyRepository.save(company);
    }

    public List<Company> getAllCompanies(){
        return this.companyRepository.findAll();
    }

    public Company updateCompany (Company reqCompany){
        Optional<Company> companyOptional = this.companyRepository.findById(reqCompany.getId());
        if (companyOptional.isPresent())
        {
            Company currentCompany = companyOptional.get();
            currentCompany.setName(reqCompany.getName());
            currentCompany.setAddress(reqCompany.getAddress());
            currentCompany.setLogo(reqCompany.getLogo());
            currentCompany.setDescription(reqCompany.getDescription());
            return this.companyRepository.save(currentCompany);
        }
        return null;
    }

    public void deleteCompany (Long id){
        this.companyRepository.deleteById(id);
    }
}
